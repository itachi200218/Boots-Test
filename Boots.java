import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Boots {
    private WebDriver driver;
    private WebDriverWait wait;

    public Boots(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void test1(String search) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("AlgoliaSearchInput"))).sendKeys(search);
    }

    public void test2() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("onetrust-accept-btn-handler"))).click();
    }

    public void submit() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("algolia-search-button"))).click();
    }

    public void Addcart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#add2CartBtn_1895479 > div"))).click();
    }

    public void totalCart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#oct-basket-container > div > span > button > svg > path"))).click();
    }

    public void check() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout-now-cta"))).click();
    }

    public void username(String user) {
       driver.findElement(By.id("gigya-loginID-126189670420823710")).sendKeys(user);
    }

    public void password(String pass) {
        driver.findElement(By.id("gigya-password-21094567555302330")).sendKeys(pass);
    }

    public void Login() {
        driver.findElement(By.id("new-input-button")).click();
    }

    public void addone() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#main > div > div.oct-checkout.oct-checkout--small-device > div.oct-checkout__main > div.oct-gift-card > div > div > button"))).click();
    }

    public void giftcard(String card) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("gift-card-number-input"))).sendKeys(card);
    }

    public void Pin(String pin) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("gift-card-pin-input"))).sendKeys(pin);
    }

    public void placeOrder() {
        driver.findElement(By.xpath("//*[contains(text(), 'PLACE ORDER')]")).click();
    }
}
