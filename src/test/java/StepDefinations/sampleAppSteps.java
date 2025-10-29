package StepDefinations;

import PageClass.HomePage;
import PageClass.SampleAppPage;
import io.cucumber.java.en.And;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class sampleAppSteps {
    WebDriver driver;
    HomePage homepage;
    SampleAppPage sampleAppPage;

    @Given("I lunch the browser")
    public void i_lunch_the_browser() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get("http://uitestingplayground.com/");
        homepage = new HomePage(driver);
        sampleAppPage = new SampleAppPage(driver);
    }

    @And("I open the Sample App page")
    public void i_open_the_sample_app_page() {
       // driver.get("http://uitestingplayground.com/");
        homepage.clickSampleAppLink();
    }

    @When("I set userName as {string}")
    public void i_set_user_name_as(String string) {
        sampleAppPage.setUserName("Mayeed");
    }

    @When("I set password as {string}")
    public void i_set_password_as(String string) {
        sampleAppPage.setPassWord("pwd");
    }

    @When("I click on Login button")
    public void i_click_on_login_button() throws InterruptedException {
        sampleAppPage.clickLoginButton();
    }

    @Then("I observe the Welcome Message")
    public void i_observe_the_welcome_message() {
        String verifyMsg = sampleAppPage.getWelcomeMessage();
        Assert.assertEquals(verifyMsg, "Welcome, Mayeed!");
        driver.close();
    }
}
