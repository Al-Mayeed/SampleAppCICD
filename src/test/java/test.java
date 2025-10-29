import PageClass.HomePage;
import PageClass.SampleAppPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.BaseClass;

public class test extends BaseClass {

    @Description("Verify Sample App with username and password")
    @Epic("E001")
    @Feature("Feature1: Sample App test")
    @Story("Story name: Welcome Message verification")
    @Step("Simple Step")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void sampleAppTestCase() throws InterruptedException {
        HomePage homepage=new HomePage(driver);
        SampleAppPage sampleAppPage=new SampleAppPage(driver);
        homepage.clickSampleAppLink();
        sampleAppPage.setUserName("Mayeed");
        sampleAppPage.setPassWord("pwd");
        sampleAppPage.clickLoginButton();
        String verifyMsg=sampleAppPage.getWelcomeMessage();
        Assert.assertEquals(verifyMsg, "Welcome, Mayeed!");

    }

}
