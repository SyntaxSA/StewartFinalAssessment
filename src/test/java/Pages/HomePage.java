package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{


    @FindBy(xpath = "//button[.//span[text()='Login']]")
    WebElement loginButton;

    public HomePage(WebDriver driver) {

        super(driver);
    }

    public void clickLoginButton() {
        click(loginButton);

    }

}
