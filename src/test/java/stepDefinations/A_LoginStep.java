 package stepDefinations;


import org.apache.logging.log4j.LogManager;
import org.testng.Assert;

import base.Base;
import io.cucumber.java.en.*;
import pageObject.*;

public class A_LoginStep extends Base{
	private static final org.apache.logging.log4j.Logger logger = LogManager.getLogger(A_LoginStep.class);
	HomePage homePage;
	
	
	
	@Given("user is home page")
	public void user_is_home_page() {
	    // Write code here that turns the phrase above into concrete actions
	    try {
	    	logger.debug("Reached Method");
	    	getdriver().get(this.getUrl());
	    	logger.debug("URL Launched");
	    	getdriver().manage().window().maximize();
	    	logger.debug("Window Maximized");
	    }catch(Exception ex) {
	    	
	    }
	}

    @When("user enter city checkin checkout")
    public void user_enter_city_checkin_checkout() {
    	try {
	    	homePage.getSearchcity().sendKeys("Delhi");
	    	homePage.getDatePicker().click();
	    	homePage.getDateCheckin().click();
	    	homePage.getDateCheckout().click();
	    	homePage.getSearchBtn().click();
	    }catch(Exception ex) {
	    	
	    }
    	}

    @Then("Page Functionality is validated")
    public void page_functionality_is_validated() {
    	try {
	    	
	    }catch(Exception ex) {
	    	
	    }

	
}
}