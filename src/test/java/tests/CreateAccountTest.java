package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import base.BaseTest;
import pages.HomePage;
import pages.CreateAccountPage;
import pages.TermsPage;

import java.util.Set;

public class CreateAccountTest extends BaseTest {

    @Test
    public void testCreateAccountFlow() {

        HomePage home = new HomePage(driver);
        home.clickCreateAccount();

        String actualTitle = driver.getTitle();
        System.out.println("Create Account Page Title: " + actualTitle);
        Assert.assertTrue(actualTitle.toLowerCase().contains("rediffmail"));

        CreateAccountPage accountPage = new CreateAccountPage(driver);
        int linkCount = accountPage.getLinkCount();
        System.out.println("Total links: " + linkCount);

        String parentWindow = driver.getWindowHandle();
        accountPage.clickTermsLink();

        Set<String> allWindows = driver.getWindowHandles();
        for (String win : allWindows) {
            if (!win.equals(parentWindow)) {
                driver.switchTo().window(win);

                TermsPage terms = new TermsPage(driver);
                String childTitle = terms.getTitle();
                System.out.println("Child Window Title: " + childTitle);

                Assert.assertTrue(childTitle.toLowerCase().contains("terms"));

                driver.close();
            }
        }

        driver.switchTo().window(parentWindow);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}