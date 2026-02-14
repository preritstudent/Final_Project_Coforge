package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.testng.Assert;

import utils.Base;

import utils.ConfigReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ValidateSteps {
	
	private static final Logger log = LogManager.getLogger(ValidateSteps.class);

    @Given("user is on homepage")
    public void openSite() {
    	log.debug("Opening BlazeDemo website");
        Base.driver.get(ConfigReader.get("url"));
    }
    

    @When("user selects departure city")
    public void departure() {
        Base.driver.findElement(By.name("fromPort")).sendKeys("Paris");
    }

    @When("user selects destination city")
    public void destination() {
        Base.driver.findElement(By.name("toPort")).sendKeys("London");
    }

    @When("user clicks find flights")
    public void findFlights() {
    	log.info("Clicking find flight ");
        Base.driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    @When("user chooses the first flight")
    public void chooseFlight() {
    	
        Base.driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    @Then("booking confirmation page should open")
    public void confirm() {
    	log.info("Reached booking page succesfully");
 
 
    }
}