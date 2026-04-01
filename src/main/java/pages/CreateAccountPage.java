package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CreateAccountPage {
    WebDriver driver;

    By allLinks = By.tagName("a");
    By termsLink = By.partialLinkText("terms");  

    public CreateAccountPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getLinkCount() {
        List<WebElement> links = driver.findElements(allLinks);
        for (WebElement link : links) {
            System.out.println(link.getText() + " --> " + link.getAttribute("href"));
        }
        return links.size();
    }

    public void clickTermsLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement terms = wait.until(ExpectedConditions.elementToBeClickable(termsLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", terms);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", terms);
    }
}