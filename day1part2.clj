(ns day1
  (:require [clojure.string :as str]))

(def ids
  (->> (slurp "day1.txt")
       str/split-lines
       (map parse-long)))

(def bottom-three-ids-multiplied
  (->> ids
       frequencies
       (sort-by second <)
       (take 3)
       (map first)
       (apply *)))

(println bottom-three-ids-multiplied)
