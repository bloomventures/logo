(ns bloom.logo.core
  (:require
    [bloom.omni.core :as omni]))

(def config
  {:omni/title "Bloom Logo"
   :omni/cljs {:main "bloom.logo.core"}})

(defn start! []
  (omni/start! omni/system config))

(defn stop! []
  (omni/stop!))
