package pagedetailspkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FBLoginPage {

    WebDriver driver;

    @FindBy(name = "email")
    WebElement username;

    @FindBy(name = "pass")
    WebElement password;
    @FindBy(id = "Login")
    WebElemnt login;

    public FBLoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);

    }

}