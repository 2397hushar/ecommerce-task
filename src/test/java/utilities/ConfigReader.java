package utilities;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    
    static {
        try {
            properties = new Properties();
            InputStream input = ConfigReader.class.getClassLoader()
                    .getResourceAsStream("config.properties");
            
            if (input != null) {
                properties.load(input);
                input.close();
                System.out.println("Config properties loaded successfully");
            } else {
                System.out.println("Config file not found, using default values");
                setDefaultProperties();
            }
        } catch (Exception e) {
            System.out.println("Error loading config, using defaults: " + e.getMessage());
            setDefaultProperties();
        }
    }
    
    private static void setDefaultProperties() {
        properties = new Properties();
        properties.setProperty("browser", "edge");
        properties.setProperty("url", "https://www.saucedemo.com/v1/index.html");
        properties.setProperty("username", "standard_user");
        properties.setProperty("password", "secret_sauce");
        properties.setProperty("implicit.wait", "10");
        properties.setProperty("edge.driver.path", "C:\\Users\\Tushar Here\\selenium\\workselenium\\driver\\msedgedriver.exe");
    }
    
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    public static String getBrowser() {
        return getProperty("browser");
    }
    
    public static String getUrl() {
        return getProperty("url");
    }
    
    public static String getUsername() {
        return getProperty("username");
    }
    
    public static String getPassword() {
        return getProperty("password");
    }
    
    public static int getImplicitWait() {
        try {
            return Integer.parseInt(getProperty("implicit.wait"));
        } catch (Exception e) {
            return 10;
        }
    }
    
    public static String getEdgeDriverPath() {
        return getProperty("edge.driver.path");
    }
}