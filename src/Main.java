import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;

public class Main {
    private static final int ARG_COUNT = 4;

    public static void main(String[] args) {
        try {
            Map<String, Path> paths = readPaths(args);
            String source = Files.readString(paths.get("--input"));
            String result = translate(source);
            Files.write(paths.get("--output"), result.getBytes(StandardCharsets.UTF_8));
        } catch (IOException | IllegalArgumentException | ParseException | TokenMgrError e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.exit(1);
        }
    }

    private static Map<String, Path> readPaths(String[] args) {
        String usage = "Использование: --input файл.conf --output файл.yaml";
        if (args.length != ARG_COUNT) {
            throw new IllegalArgumentException(usage);
        }

        Map<String, Path> paths = new HashMap<>();
        for (int i = 0; i < args.length; i += 2) {
            paths.put(args[i], Path.of(args[i + 1]));
        }

        if (!paths.containsKey("--input") || !paths.containsKey("--output")) {
            throw new IllegalArgumentException(usage);
        }
        return paths;
    }

    private static String translate(String source) throws ParseException {
        Config parser = new Config(new StringReader(source));
        Object data = parser.document();

        DumperOptions options = new DumperOptions();
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        return new Yaml(options).dump(data);
    }
}