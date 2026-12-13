package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashBoardPage extends BasePage{

    @FindBy(xpath = "//span[text()='Welcome']")
    WebElement welcomeText;

    public DashBoardPage(WebDriver driver){
        super(driver);

    }

    public void verifyLoginSuccess() {
        verifyElementIsDisplayed(welcomeText);

    }



}
