(defproject dje-aoc-cljn "0.1"
  :license {:name "MIT"
            :url "https://opensource.org/license/mit"}
  :dependencies []
  :plugins [[org.jank-lang/lein-jank "2026.11-1"]]
  :middleware [leiningen.jank/middleware]
  :main dje-aoc-cljn.main
  :profiles {:base {:jank {:target-dir "target/debug"
                           :optimization-level 0}}
             :release {:jank {:target-dir "target/release"
                              :optimization-level 3
                              ;; Compile up front, so timings exclude it.
                              :eager? true}}})
