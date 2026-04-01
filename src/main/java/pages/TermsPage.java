package pages;

import org.openqa.selenium.WebDriver;

public class TermsPage {
    WebDriver driver;

    public TermsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.getTitle();
    }
}