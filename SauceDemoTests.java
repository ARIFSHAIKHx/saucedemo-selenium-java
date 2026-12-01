package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Selenium WebDriver + TestNG tests for the SauceDemo practice site.
 * Site: https://www.saucedemo.com/ (a public demo site made for practising test automation)
 */
public class SauceDemoTests extends BaseTest {

    private static final String BASE_URL = "https://www.saucedemo.com/";
    private static final String PASSWORD = "secret_sauce"; // shared password shown on the login page

    // ---------- helper methods ----------

    /** Explicit wait: waits until the element is visible, then returns it. */
    private WebElement waitFor(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void login(String username, String password) {
        driver.get(BASE_URL);
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
    }

    private void addBackpackToCart() {
        waitFor(By.id("add-to-cart-sauce-labs-backpack")).click();
    }

    private String getErrorText() {
        return waitFor(By.cssSelector("[data-test='error']")).getText();
    }

    // ---------- login tests ----------

    @Test(description = "TC01 - Valid login opens the Products page")
    public void tc01_validLogin() {
        login("standard_user", PASSWORD);
        WebElement heading = waitFor(By.className("title"));
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        Assert.assertEquals(heading.getText(), "Products");
    }

    @Test(description = "TC02 - Wrong password shows an error")
    public void tc02_invalidPassword() {
        login("standard_user", "wrong_password");
        Assert.assertTrue(getErrorText().contains("do not match"));
    }

    @Test(description = "TC03 - Locked-out user cannot log in")
    public void tc03_lockedOutUser() {
        login("locked_out_user", PASSWORD);
        Assert.assertTrue(getErrorText().contains("locked out"));
    }

    @Test(description = "TC04 - Empty username shows an error")
    public void tc04_emptyUsername() {
        login("", PASSWORD);
        Assert.assertTrue(getErrorText().contains("Username is required"));
    }

    // ---------- cart tests ----------

    @Test(description = "TC05 - Adding an item updates the cart badge")
    public void tc05_addItemToCart() {
        login("standard_user", PASSWORD);
        addBackpackToCart();
        WebElement badge = waitFor(By.className("shopping_cart_badge"));
        Assert.assertEquals(badge.getText(), "1");
    }

    @Test(description = "TC06 - Removing an item clears the cart badge")
    public void tc06_removeItemFromCart() {
        login("standard_user", PASSWORD);
        addBackpackToCart();
        waitFor(By.id("remove-sauce-labs-backpack")).click();
        // the cart badge should disappear when the cart is empty
        boolean badgeGone = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(By.className("shopping_cart_badge")));
        Assert.assertTrue(badgeGone);
    }

    // ---------- checkout tests ----------

    @Test(description = "TC07 - End-to-end checkout shows the order confirmation")
    public void tc07_checkoutEndToEnd() {
        login("standard_user", PASSWORD);
        addBackpackToCart();
        driver.findElement(By.className("shopping_cart_link")).click();
        waitFor(By.className("cart_item"));
        driver.findElement(By.id("checkout")).click();

        waitFor(By.id("first-name")).sendKeys("Test");
        driver.findElement(By.id("last-name")).sendKeys("User");
        driver.findElement(By.id("postal-code")).sendKeys("411001");
        driver.findElement(By.id("continue")).click();

        waitFor(By.id("finish")).click();
        WebElement confirmation = waitFor(By.className("complete-header"));
        Assert.assertTrue(confirmation.getText().toLowerCase().contains("thank you for your order"));
    }

    @Test(description = "TC08 - Checkout without a first name shows an error")
    public void tc08_checkoutWithoutFirstName() {
        login("standard_user", PASSWORD);
        addBackpackToCart();
        driver.findElement(By.className("shopping_cart_link")).click();
        waitFor(By.id("checkout")).click();

        waitFor(By.id("last-name")).sendKeys("User");
        driver.findElement(By.id("postal-code")).sendKeys("411001");
        driver.findElement(By.id("continue")).click();

        Assert.assertTrue(getErrorText().contains("First Name is required"));
    }
}
