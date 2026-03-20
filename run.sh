#!/bin/bash
export JAVA_HOME="$HOME/.local/java/jdk-21.0.5+11"
export PATH="$JAVA_HOME/bin:$PATH"

CLASSPATH="$HOME/.local/lib/clojure-1.12.0.jar:$HOME/.local/lib/spec.alpha-0.5.238.jar:$HOME/.local/lib/core.specs.alpha-0.4.74.jar:src"

exec java -cp "$CLASSPATH" clojure.main -m hello-world.core