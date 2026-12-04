(ns day01.core
  (:require [clojure.string :as str]))

(def colors "roygbv")

(defn dist [a b]
  (let [d (mod (- (str/index-of colors b)
                  (str/index-of colors a))
               6)]
    (if (zero? d) 6 d)))

(defn total [program]
  (->> (str "r" program)
       (partition 2 1)
       (map (fn [[a b]] (dist a b)))
       (apply +)))

(defn -main []
  (println "Total distance:"
           (total (str/trim (slurp "day2.txt")))))
