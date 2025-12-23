package MyStepDefs;

import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class registrationStepDefs {

    private void waitAndSendKeys(WebDriver driver, By locator, String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        Objects.requireNonNull(wait.until(ExpectedConditions.visibilityOfElementLocated(locator))).sendKeys(text);
    }

    private WebElement waitForVisibility(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void waitAndClick(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        Objects.requireNonNull(wait.until(ExpectedConditions.visibilityOfElementLocated(locator))).click();
    }

    WebDriver driver;

    @After
    public void teardown() {
        driver.quit();
    }

    @Given("I am on the web page {string} in the {}")
    public void iAmOnTheWebPageInThe(String url, String browser) {
        switch (browser) {
            case "Chrome" -> {
                ChromeOptions options = new ChromeOptions();
//                options.addArguments("--remote-allow-origins=*"); // Löser ofta kommunikationsproblem
//                options.addArguments("--incognito");
//                options.addArguments("--headless=new");
//                options.addArguments("--disable-gpu");
//                options.addArguments("--no-sandbox");
                driver = new ChromeDriver(options);
            }
            case "Firefox" -> driver = new FirefoxDriver();
            case "Edge" -> driver = new EdgeDriver();
        }
        driver.get(url);
    }

    @When("I fill the registration form with {string}, {string}, {string}, {string}, {string}")
    public void iFillTheRegistrationFormWith(String dateOfBirth, String firstName, String lastName, String email, String password) {
        waitAndSendKeys(driver, By.cssSelector("#dp"), dateOfBirth);
        waitAndSendKeys(driver, By.cssSelector("#member_firstname"), firstName);
        waitAndSendKeys(driver, By.cssSelector("#member_lastname"), lastName);
        waitAndSendKeys(driver, By.cssSelector("#member_emailaddress"), email);
        waitAndSendKeys(driver, By.cssSelector("#member_confirmemailaddress"), email);
        waitAndSendKeys(driver, By.cssSelector("#signupunlicenced_password"), password);
        waitAndSendKeys(driver, By.cssSelector("#signupunlicenced_confirmpassword"), password);
    }

    @And("I submit the form")
    public void iSubmitTheForm() {
        driver.findElement(By.cssSelector("label[for='signup_basketballrole_22']")).click();
        driver.findElement(By.cssSelector("label[for='sign_up_25']")).click();
        driver.findElement(By.cssSelector("label[for='sign_up_26']")).click();
        driver.findElement(By.cssSelector("label[for='fanmembersignup_agreetocodeofethicsandconduct']")).click();
        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    @Then("I should see the registration confirmed message")
    public void iShouldSeeTheRegistrationConfirmedMessage() {

        WebElement title = waitForVisibility(driver, By.tagName("h2"));
        assertTrue(title.isDisplayed(), "Something went wrong.");
    }

    @When("I fill the registration form with {string}, {string}, {string}, {string}, {string}, {string}")
    public void iFillTheRegistrationFormWith(String dateOfBirth, String firstName, String lastName, String email, String password, String confirmPassword) {
        waitAndSendKeys(driver, By.cssSelector("#dp"), dateOfBirth);
        waitAndSendKeys(driver, By.cssSelector("#member_firstname"), firstName);
        waitAndSendKeys(driver, By.cssSelector("#member_lastname"), lastName);
        waitAndSendKeys(driver, By.cssSelector("#member_emailaddress"), email);
        waitAndSendKeys(driver, By.cssSelector("#member_confirmemailaddress"), email);
        waitAndSendKeys(driver, By.cssSelector("#signupunlicenced_password"), password);
        waitAndSendKeys(driver, By.cssSelector("#signupunlicenced_confirmpassword"), confirmPassword);
    }

    @Then("I should see a fail message")
    public void iShouldSeeAFailMessage() {
        WebElement failMessage = driver.findElement(By.cssSelector(".field-validation-error"));
        assertTrue(failMessage.isDisplayed());
    }

    @And("I submit the form without accepting terms and conditions")
    public void iSubmitTheFormWithoutAcceptingTermsAndConditions() {
        driver.findElement(By.cssSelector("label[for='signup_basketballrole_22']")).click();
        driver.findElement(By.cssSelector("label[for='sign_up_26']")).click();
        driver.findElement(By.cssSelector("label[for='fanmembersignup_agreetocodeofethicsandconduct']")).click();
        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }
}
