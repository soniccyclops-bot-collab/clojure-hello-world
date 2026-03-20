(ns hello-world.core
  (:import [java.net ServerSocket]
           [java.io PrintWriter BufferedReader InputStreamReader]))

(defn handle-request [socket]
  (try
    (with-open [in (BufferedReader. (InputStreamReader. (.getInputStream socket)))
                out (PrintWriter. (.getOutputStream socket) true)]
      ;; Read the HTTP request (we'll ignore it for simplicity)
      (let [request-line (.readLine in)]
        (println "Request:" request-line))
      
      ;; Send HTTP response
      (.println out "HTTP/1.1 200 OK")
      (.println out "Content-Type: text/html")
      (.println out "Content-Length: 200")
      (.println out "Connection: close")
      (.println out "")
      (.println out "<html><body>")
      (.println out "<h1>Hello, World! 🔴</h1>")
      (.println out "<p>SonicCyclops Clojure web server is running!</p>")
      (.println out "<p>Java: " (System/getProperty "java.version") "</p>")
      (.println out "<p>Clojure: " (clojure-version) "</p>")
      (.println out "</body></html>")
      (.flush out))
    (catch Exception e
      (println "Error handling request:" (.getMessage e)))))

(defn start-server [port]
  (let [server-socket (ServerSocket. port)]
    (println "Starting Clojure web server on port" port "...")
    (println "Access at http://192.168.1.31:" port)
    (while true
      (try
        (let [client-socket (.accept server-socket)]
          (future 
            (handle-request client-socket)
            (.close client-socket)))
        (catch Exception e
          (println "Error accepting connection:" (.getMessage e)))))))

(defn -main []
  (start-server 3000))