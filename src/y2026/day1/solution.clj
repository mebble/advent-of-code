(ns y2026.day1.solution
  (:require [clojure.string :as s]))

;; Part 1
(->> (slurp "src/y2026/day1/input.txt")
     (s/split-lines)
     (map parse-long)
     (frequencies)
     (sort-by second >)
     (take 3)
     (map first)
     (apply *))

;; Part 2
(->> (slurp "src/y2026/day1/input.txt")
     (s/split-lines)
     (map parse-long)
     (frequencies)
     (sort-by second <)
     (take 3)
     (map first)
     (apply *))
