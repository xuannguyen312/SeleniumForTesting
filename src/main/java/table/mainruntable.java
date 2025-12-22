package table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static table.testUItableDemo.getColumnHeaderName;
import static table.testUItableDemo.getTableCellValue;


public class mainruntable {
    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        //disable automation bar
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        // Disable password save dialog
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        driver.get("https://www.letskodeit.com/practice");
        Thread.sleep(5000);

        String locatorTable = "//table[@id='product']/";
        //String value = getTableCellValue(driver, locatorTable, 2,"Course");
        //System.out.println(value); // Selenium WebDriver With Java
        String getHeaderName = getColumnHeaderName(driver, locatorTable, 1);
        System.out.println(getHeaderName);

    }
}
