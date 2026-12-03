(ns y2026.day2.solution
  (:require [clojure.string :as s]))

(def waypoint-pattern "roygbv")
(def waypoints (cycle waypoint-pattern))

(defn step-thru-program [acc instruction]
  (let [{waypoints :waypoints} acc
        [wps-taken wps-remaining] (->> waypoints
                                       (rest)
                                       (split-with (fn [wp] (not= wp instruction))))
        steps (inc (count wps-taken))]
    {:steps steps
     :waypoints wps-remaining}))

;; Part 1
(let [program (->>
               (slurp "src/y2026/day2/input.txt")
               (s/trim)
               (apply vector))]
  (->> program
       (reductions step-thru-program {:steps 0
                                      :waypoints waypoints})
       (map :steps)
       (reduce +)))

;; roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
;; r - v5 b4 g3 y2 o1 r6

(def score-pattern (range 6 0 -1))
(def scores (rest (cycle score-pattern)))
(def score-map-keys (->> waypoint-pattern
                         (reverse)
                         (cycle)
                         (drop-while #(not= \r %))
                         (take (count waypoint-pattern))))

(def score-map (->> waypoint-pattern
                    (reverse)
                    (cycle)
                    (partition 6 1)
                    (take 6)
                    (map (fn [part] (map vector part scores)))
                    (map #(into {} %))
                    (map vector score-map-keys)
                    (into {})))

score-map

