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

(def score-pattern (range 6 0 -1))
(def scores-cycle (rest (cycle score-pattern)))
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
                    (map (fn [part] (map vector part scores-cycle)))
                    (map #(into {} %))
                    (map vector score-map-keys)
                    (into {})))

(do

  (defn get-best-move [scores program]
    (let [program (map vector (range) program)
          [index move] (reduce (fn [acc m] (if (> (-> m second scores)
                                                  (-> acc second scores))
                                             m
                                             acc)) program)]
      {:move-index index
       :move move
       :score (scores move)}))

  (get-best-move {\v 5, \b 4, \g 3, \y 2, \o 1, \r 6} [\y \o \r \b \r \v]))

(defn step-farthest [{:keys [waypoint program _steps] :as all}]
  (if (empty? program)
    (assoc all :program nil)
    (let [scores (score-map waypoint)
          {index :move-index
           move :move
           steps :score} (get-best-move scores program)
          new-program (concat (take index program)
                              (rest (drop index program)))
          new-wp move]
      {:program new-program
       :waypoint new-wp
       :steps steps})))

;; Part 2
(let [program (->>
               (slurp "src/y2026/day2/input.txt")
               (s/trim)
               (apply vector))]
  (->> {:program program :waypoint \r :steps 0}
       (iterate step-farthest)
       (partition-by (fn [{:keys [program]}] (nil? program)))
       (first)
       (map :steps)
       (reduce +)))

