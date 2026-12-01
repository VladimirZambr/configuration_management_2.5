#!/bin/sh
set -eu

# Библиотеки и классы ищем рядом со скриптом, не меняя текущую папку.
project_dir=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
classpath="$project_dir/build/classes:$project_dir/build/lib/yaml.jar"

if [ ! -f "$project_dir/build/classes/Main.class" ] || [ ! -f "$project_dir/build/lib/yaml.jar" ]; then
    echo "Проект не собран." >&2
    exit 1
fi

exec java -cp "$classpath" Main "$@"