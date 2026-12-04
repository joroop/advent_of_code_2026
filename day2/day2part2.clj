(ns day02.part2
  (:require [clojure.string :as str]))

(def colors "roygbv")

(defn dist [a b]
  (let [d (mod (- (str/index-of colors b)
                  (str/index-of colors a))
               6)]
    (if (zero? d) 6 d)))

(defn rearranged-total [program]
  (loop [pos \r
         counts (frequencies program)
         sum 0]
    (if (empty? counts)
      sum
      (let [nxt (apply max-key #(dist pos %) (keys counts))
            left (dec (counts nxt))]
        (recur nxt
               (if (zero? left)
                 (dissoc counts nxt)
                 (assoc counts nxt left))
               (+ sum (dist pos nxt)))))))

(defn -main []
  (println "Part 2:" (rearranged-total (str/trim (slurp "day2.txt")))))
