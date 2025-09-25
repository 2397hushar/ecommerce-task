package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import java.time.Duration;

public class BrowserUtils {
    private static WebDriver driver;
    
    public static WebDriver getDriver() {
        if (driver == null) {
            String browser = ConfigReader.getBrowser().toLowerCase();
            
            switch (browser) {
                case "edge":
                    setupEdgeDriver();
                    break;
                case "chrome":
                default:
                    setupChromeDriver();
                    break;
            }
            
            
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(ConfigReader.getImplicitWait()));
        }
        return driver;
    }
    
    private static void setupChromeDriver() {
        try {
            io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            System.out.println("Chrome browser launched successfully");
        } catch (Exception e) {
            System.out.println("WebDriverManager failed, trying local Chrome driver...");
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\Tushar Here\\selenium\\workselenium\\driver\\msedgedriver.exe");
            driver = new ChromeDriver();
        }
    }
    
    private static void setupEdgeDriver() {
        try {
            
            io.github.bonigarcia.wdm.WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
            System.out.println("Edge browser launched via WebDriverManager");
        } catch (Exception e) {
            System.out.println("WebDriverManager failed, trying local Edge driver...");
            
            System.setProperty("webdriver.edge.driver", "C:\\Users\\Tushar Here\\selenium\\workselenium\\driver\\msedgedriver.exe");
            EdgeOptions options = new EdgeOptions();
            options.addArguments("--remote-allow-origins=*");
            driver = new EdgeDriver(options);
            System.out.println("Edge browser launched via local driver");
        }
    }
    
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
            System.out.println("Browser closed");
        }
    }
}