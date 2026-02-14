package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPS = new Properties();
    private static volatile boolean loaded = false;

    private ConfigReader() {}

    private static void loadIfNeeded() {
        if (loaded) return;
        synchronized (ConfigReader.class) {
            if (loaded) return;
//            String path = System.getProperty("C:\\Users\\Prerit.Gautam\\eclipse-workspace\\FinalAssignment\\src\\main\\resources\\data.properties");
            try (InputStream in = ConfigReader.class
            		.getClassLoader().getResourceAsStream("data.properties")) {
            	if (in==null) {
            		throw new RuntimeException("data.properties not found");
            	}
                PROPS.load(in);
                loaded = true;
            } catch (IOException e) {
                throw new RuntimeException("Failed to load config file at: ", e);
            }
        }
    }

    public static String get(String key) {
        loadIfNeeded();
        // System property override wins
        String sys = System.getProperty(key);
        return (sys != null) ? sys : PROPS.getProperty(key);
    }

    public static String get(String key, String defaultValue) {
        String v = get(key);
        return (v != null) ? v : defaultValue;
    }

    public static int getInt(String key, int defaultValue) {
        String v = get(key);
        try {
            return (v != null) ? Integer.parseInt(v.trim()) : defaultValue;
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }

    public static boolean getBool(String key, boolean defaultValue) {
        String v = get(key);
        return (v != null) ? Boolean.parseBoolean(v.trim()) : defaultValue;
    }
}