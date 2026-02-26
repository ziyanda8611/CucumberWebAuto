package StepDefinitions;


import Utils.Base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps extends Base {


    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        loginPage.clickNavLoginButton();
  
    }
    @When("I enter valid username {}")
    public void i_enter_valid_username(String username) {
        loginPage.enterUsername(username);
     
    }
    @And("I enter valid password {}")
    public void i_enter_valid_password(String password) {
        loginPage.enterPassword(password);

        
    }
    @And("I click the login button")
    public void i_click_the_login_button() {
        loginPage.clickLoginButton();
        
       
    }
    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        String actualValue = loginPage.getLoginSuccessMessage();
        System.out.println("Actual login success message: " + actualValue);
        String expectedValue = "Welcome back, Ziyanda! \uD83D\uDC4B";
        Assert.assertEquals(actualValue, expectedValue, "Expected message: " + expectedValue + ", but got: " + actualValue);
        
       
    }
 /*   @When("I select learn from the menu")
    public void i_select_learn_from_the_menu() {
        clickdropdown.clickLearnFromMenu();
        
       
    }
    @And("I chose learning material from the dropdown")
    public void i_chose_learning_material_from_the_dropdown() {
        clickdropdown.clickLearningMaterialFromDropdown();
        
       
    }
    @Then("I should see the web auto basic form task bar")
    public void i_should_see_the_web_auto_basic_form_task_bar() {
        String actualValue = landingPage.getLandingPageSuccessMessage();
        System.out.println("Actual landingPage success message: " + actualValue);
        String expectedValue = "Welcome back, Ziyanda! \uD83D\uDC4B";
        Assert.assertEquals(actualValue, expectedValue, "Expected message: " + expectedValue + ", but got: " + actualValue);
        
       
    }
    @When("I click on web auto basic form button")
    public void i_click_on_web_auto_basic_form_button() {
        ClickWebAutoBasicForm.clickWebAutoBasicFormButton();
        
       
    }
    @Then("I should be navigated to the Selenium Practice Form page")
    public void i_should_be_navigated_to_the_selenium_practice_form_page() {
        String actualValue = landingPage.getLandingPageSuccessMessage();
        System.out.println("Actual landingPage success message: " + actualValue);
        String expectedValue = "Selenium Practice Form - Compact \uD83D\uDC4B";
        Assert.assertEquals(actualValue, expectedValue, "Expected message: " + expectedValue + ", but got: " + actualValue);
        
       
    } */

            
    
}