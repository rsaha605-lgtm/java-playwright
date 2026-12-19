package utils;

public class ConfigReader package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/*
 * ConfigReader reads settings from src/test/resources/config.properties
 *
 * Usage:
 * String url = ConfigReader.get("base.url");
 * boolean headless = ConfigReader.getBoolean("headless");
 *
 * A value given on the command line wins over the file:
 * mvn test -Dheadless=true
 */
public class ConfigReader {

    private static final String FILE_NAME = "config.properties";
    private static final Properties properties = new Properties();

    public static String get(String key) {
// 1. Command line value (-Dkey=value) wins
        String value = System.getProperty(key);

// 2. Otherwise use the value from config.properties
        if (value == null) {
            value = properties.getProperty(key);
        }

        if (value == null) {
            throw new RuntimeException("Missing setting '" + key + "' in " + FILE_NAME);
        }
        return value.trim();
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}{
}
