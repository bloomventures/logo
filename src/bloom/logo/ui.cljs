(ns bloom.logo.ui
  (:require
    [clojure.pprint :as pprint]
    [clojure.string :as string]
    [reagent.core :as r]
    [reagent.dom.server :as rserve]
    [bloom.logo.data :as data]))

(defn points->viewbox [points]
  (let [x-min (->> points (map first) (apply min))
        x-max (->> points (map first) (apply max))
        y-min (->> points (map second) (apply min))
        y-max (->> points (map second) (apply max))]
    (str x-min " " y-min " " x-max " " y-max)))

(defn points->path [[[x y] & rest-points]]
  (str "M" x " " y "L" (->> rest-points
                            (map (fn [[x y]]
                                   (str x " " y)))
                            (string/join "L"))
       "z"))

(defn svg-view []
  (let [{:keys [colors shards]} data/logo
        all-points (->> shards
                        (mapcat (fn [s]
                                  (vals (s :points)))))]
    [:svg {:xmlns "http://www.w3.org/2000/svg"
           :view-box (points->viewbox all-points)}
     (into [:g]
           (for [shard shards]
             (into [:g]
                   (for [shape (shard :shapes)]
                     [:path {:fill (colors (shape :color))
                             :d (->> (shape :points)
                                     (map (shard :points))
                                     (points->path))}]))))]))

(defn svg-optimized-view []
  (let [{:keys [colors shards]} data/logo
        all-points (->> shards
                        (mapcat (fn [s]
                                  (vals (s :points)))))]
    (into
      [:svg {:xmlns "http://www.w3.org/2000/svg"
             :view-box (points->viewbox all-points)}]
      ;; combine shapes with same color into single paths
      ;; TODO consider: switch to relative paths (SVGOMG resulted in increase)
      ;; TODO consider: rotating points to find most optimal one to start with given relative values
      ;; TODO consider: skipping z (fill will close path anyway)
      (->> shards
           (mapcat (fn [shard]
                     (map (fn [shape]
                            {:points (map (shard :points) (shape :points))
                             :color (colors (shape :color))})
                          (shard :shapes))))
           (group-by :color)
           (map (fn [[color shapes]]
                  (into [:path {:fill color
                                :d (->> shapes
                                        (map :points)
                                        (map points->path)
                                        (string/join ""))}])))))))

(defonce optimized? (r/atom false))

(defn app-view []
  (let [view (if @optimized?
               svg-optimized-view
               svg-view)]
    [:div#app {:style (case data/variant
                        :variant/dark-on-light {:color "black"
                                                :background "white"}
                        :variant/light-on-dark {:color "white"
                                                :background "black"})}
     [:style
      "body { margin: 0; padding: 2em; }"]

     [view]

     (let [s (with-out-str (pprint/pprint (view)))]
       [:div
        [:h2 "EDN (" (count s) ") "
         (if @optimized? "(Optimized)" "(Normal)")
         [:button {:on-click (fn []
                               (swap! optimized? not))}
          "Toggle"]]
        [:pre {:style {:white-space "pre-wrap"}} s]])

     (let [s (-> (rserve/render-to-static-markup [view])
                 (string/replace #"></path>" "/>"))
           s' (if @optimized?
                s
                (string/replace s #"<" "\n<"))]
       [:div
        [:h2 "HTML (" (count s') ")"]
        [:pre {:style {:white-space "pre-wrap"}} s']])]))

