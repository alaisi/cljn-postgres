(defproject com.github.alaisi/cljn-postgres "0.1-SNAPSHOT"
  :license {:name "Apache License, Version 2.0"
            :url "https://www.apache.org/licenses/LICENSE-2.0"}
  :dependencies [[org.jank-lang.commons/libpq-sys "0.1-SNAPSHOT"]]
  :plugins [[org.jank-lang/lein-jank "2026.11-1"]]
  :middleware [leiningen.jank/middleware]
  :build-dependencies [[org.jank-lang.commons/jank-build "2026.10-1"]])
