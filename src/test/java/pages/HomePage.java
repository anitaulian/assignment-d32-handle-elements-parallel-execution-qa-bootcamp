package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {
    private static final String URL = "https://www.tokopedia.com/";

    @FindBy(xpath = "//button//*[name()='svg']")
    private WebElement closePopupButton;

    // Tombol login (header)
    @FindBy(css = "button[data-testid='btnHeaderLogin']")
    private WebElement loginButton;

    // Popup login container
    private By loginPopup = By.cssSelector("article[role='dialog'][aria-modal='true']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(URL);
    }

    public void closePopup() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(closePopupButton)).click();
            wait.until(ExpectedConditions.invisibilityOf(closePopupButton));
        } catch (Exception e) {
            System.out.println("Popup tidak muncul, lanjut.");
        }
    }

    public void clickLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(loginButton));

        try {
            loginBtn.click();
        } catch (Exception e) {
            System.out.println("Normal click gagal, pakai JS click.");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginBtn);
        }
    }

    public boolean isLoginPopupDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginPopup)).isDisplayed();
    }

    // Dynamic icon "Handphone & Tablet"
    @FindBy(css = "a[data-testid='icnHomeDynamicIcon#2']")
    private WebElement handphoneTabletButton;

    public void clickHandphoneTablet() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(handphoneTabletButton));
        btn.click();
    }
}
