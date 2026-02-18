package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Assert;

public class LoginSteps {

    WebDriver driver;

    @Given("User launches the browser")
    public void user_launches_the_browser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @When("User opens the application")
    public void user_opens_the_application() {
        driver.get("https://www.saucedemo.com/");
    }

    @When("User enters username {string}")
    public void user_enters_username(String username) {
        driver.findElement(By.id("user-name")).sendKeys(username);
    }

    @When("User enters password {string}")
    public void user_enters_password(String password) {
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("User clicks on login button")
    public void user_clicks_on_login_button() {
        driver.findElement(By.id("login-button")).click();
    }

    @Then("User should be redirected to dashboard")
    public void user_should_be_redirected_to_dashboard() throws InterruptedException {

        String expectedURL = "https://www.saucedemo.com/inventory.html";
        String actualURL = driver.getCurrentUrl();

        Assert.assertEquals(expectedURL, actualURL);
        Thread.sleep(5000);
        driver.quit();
    }
}