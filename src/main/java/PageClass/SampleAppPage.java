package PageClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SampleAppPage {

    WebDriver driver;

    public SampleAppPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "input[name='UserName']")
    WebElement userName;

    @FindBy(css="input[name='Password']")
    WebElement passWord;

    @FindBy(xpath = "//button[text()='Log In']")
    WebElement button;

    @FindBy(id = "loginstatus")
    WebElement welcomeMessage;

    public void setUserName(String name){
        userName.sendKeys(name);
    }

    public void setPassWord(String pass){
        passWord.sendKeys(pass);
    }

    public void clickLoginButton() throws InterruptedException{
        button.click();
        Thread.sleep(1000);
    }

    public String getWelcomeMessage(){
        String message=welcomeMessage.getText();
        return message;
    }
}
