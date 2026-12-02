(ns day1
  (:require [clojure.string :as str]))

(def ids
  (->> (slurp "day1.txt")
       str/split-lines
       (map parse-long)
       frequencies
       (sort-by second >)))

(println (take 1205 ids))

