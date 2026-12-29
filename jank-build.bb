(require '[jank.build.util :refer [include-dir]]
         '[babashka.process :as process])

(let [includedir-server (-> {:out :string}
                            (process/shell "pg_config" "--includedir-server")
                            :out)]
  (include-dir includedir-server))
