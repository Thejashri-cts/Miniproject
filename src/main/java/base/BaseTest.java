package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import utils.DriverFactory;

public class BaseTest {
	
	protected WebDriver driver;
	
	@BeforeClass
    @Parameters("browser")
    public void setup(String browser) {
        driver = DriverFactory.getDriver(browser);   
        driver.manage().window().maximize();
        driver.get("https://www.rediff.com");
    }

}
