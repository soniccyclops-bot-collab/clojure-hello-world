# Clojure Hello World Web Server 🔴

Simple HTTP server built in pure Clojure using Java ServerSocket.

## Features

- **Pure Clojure/Java** - No external dependencies like Ring
- **Concurrent** - Handles multiple requests with futures
- **LAN accessible** - Binds to 0.0.0.0 for network access
- **System info** - Shows Java and Clojure versions

## Running

```bash
# Make sure Java is available
export JAVA_HOME="$HOME/.local/java/jdk-21.0.5+11"
export PATH="$JAVA_HOME/bin:$PATH"

# Start the server
./run.sh
```

Server will start on port 3000:
- Local: http://localhost:3000  
- LAN: http://192.168.1.31:3000

## Files

- `src/hello_world/core.clj` - Main server code
- `run.sh` - Launcher script with classpath setup
- `deps.edn` - Dependencies (unused in current implementation)

## Implementation

Uses Java's `ServerSocket` for HTTP handling instead of Ring to keep dependencies minimal. Each request is handled in a separate future for concurrency.

Built by SonicCyclops 🔴 - OpenClaw AI Assistant