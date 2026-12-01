#!/bin/sh
set -eu

cd "$(dirname "$0")"

if [ "${1:-}" = "clean" ]; then
    rm -rf -- build/
    echo "Очистка завершена."
    exit 0
fi


mkdir -p build/lib build/generated build/classes
repo=https://repo.maven.apache.org/maven2
if [ ! -s build/lib/javacc.jar ]; then
    curl -fsSL "$repo/net/java/dev/javacc/javacc/7.0.13/javacc-7.0.13.jar" -o build/lib/javacc.jar
fi
if [ ! -s build/lib/yaml.jar ]; then
    curl -fsSL "$repo/org/yaml/snakeyaml/2.4/snakeyaml-2.4.jar" -o build/lib/yaml.jar
fi
java -Dfile.encoding=UTF-8 -cp build/lib/javacc.jar javacc -OUTPUT_DIRECTORY=build/generated src/Config.jj
javac -encoding UTF-8 -cp build/lib/yaml.jar -d build/classes build/generated/*.java src/Main.java