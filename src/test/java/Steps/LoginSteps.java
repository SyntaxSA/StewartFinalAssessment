package Steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps extends Base {

    @Given("I am on home page")
    public void i_am_on_home_page() {

    }
    @And("I click login button")
    public void i_click_login_button() {
        homePage.clickLoginButton();

    }
    @And("I enter username (.*)$")
    public void i_enter_username(String username) {
        loginPage.enterUserName(email);

    }
    @And("I enter password (.*)$")
    public void i_enter_password(String passwords) {
        loginPage.enterPassword(password);
    }
    @When("I click submit button")
    public void i_click_submit_button() {
        loginPage.clickLoginButton();
    }
    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        dashBoardPage.verifyLoginSuccess();

    }

    @And("Verify Menu button exist")
    public void verifyMenuButtonExist() {

    }

    @Then("I should see an error message")
    public void iShouldSeeAnErrorMessage() {

    }
}
