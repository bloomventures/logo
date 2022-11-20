(ns bloom.logo.data)

(def variant
  #_:variant/dark-on-light
  :variant/light-on-dark)

(def logo
  {:colors (case variant
             :variant/dark-on-light
             {:light "hsl(0deg 0% 80%)" ;; white 80%
              :medium "hsl(0deg 0% 50%)" ;; white 46%
              :dark "hsl(0deg 0% 20%)" ;; white 20%
              }
             {:light "#FFFC" ;; white 80%
              :medium "#FFF7" ;; white 46%
              :dark "#FFF3" ;; white 20%
              })
   ;; a is vertex nearest center, then clockwise: b, c, d
   ;; a+ is extra depth vertext corresponding to a
   :shards [{:points {:a [237 207]
                      :a+ [227 210]
                      :b [40 101]
                      :b+ [30 110]
                      :c [7 3]
                      :c+ [0 14]
                      :d [117 30]}
             :shapes [{:points [:a :b :c :d]   :color :light}
                      {:points [:b :b+ :c+ :c] :color :dark}
                      {:points [:a :a+ :b+ :b] :color :medium}]}

            {:points {:a [266 204] ; [261 209]
                      :a+ [275 208] ; [269 215]
                      :b [284 44]
                      :c [357 0]
                      :c+ [370 7]
                      :d [365 84]
                      :d+ [378 90]}
             :shapes [{:points [:a :b :c :d]   :color :dark}
                      {:points [:c :c+ :d+ :d] :color :medium}
                      {:points [:a :d :d+ :a+] :color :light}]}

            {:points {:a [280 228]
                      :a+ [281 236]
                      :b [393 208]
                      :c [449 251]
                      :c+ [448 261]
                      :d [384 278]
                      :d+ [382 289]}
             :shapes [{:points [:a :b :c :d]   :color :medium}
                      {:points [:c :c+ :d+ :d] :color :light}
                      {:points [:a :d :d+ :a+] :color :dark}]}

            {:points {:a [264 253] ;[258 248]
                      :a+ [255 259] ; [249 254]
                      :b [333 384]
                      :c [300 470]
                      :c+ [288 471]
                      :d [232 398]
                      :d+ [222 401]}
             :shapes [{:points [:a :b :c :d]   :color :light}
                      {:points [:c :c+ :d+ :d] :color :dark}
                      {:points [:a :d :d+ :a+] :color :medium}]}

            {:points {:a [236 236]
                      :a+ [233 249]
                      :b [124 337]
                      :b+ [123 349]
                      :c [50 323]
                      :c+ [51 334]
                      :d [73 246]}
             :shapes [{:points [:a :b :c :d]   :color :medium}
                      {:points [:b :b+ :c+ :c] :color :dark}
                      {:points [:a :a+ :b+ :b] :color :light}]}]})
