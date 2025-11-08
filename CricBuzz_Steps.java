package Step_Definitions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Comman_Methods.Cricbuzz_Comman_Meth;
import Repositiry.Cricbuzz_Repo;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CricBuzz_Steps {
	
	WebDriver driver;
	Cricbuzz_Comman_Meth cm;
	Cricbuzz_Repo cr;
	 
	
	@Given("user is on the HomePage")
	public void user_is_on_the_home_page() throws Exception {
		cm=new Cricbuzz_Comman_Meth();
		driver=cm.launchChrome();
		cr=new Cricbuzz_Repo(driver);
		cm.launchApplication(driver);
		
	  }

	@When("user Click on Archive option valid username and password")
	public void user_click_on_archive_option_valid_username_and_password() throws Exception {
		System.out.println(cr.Archive.isDisplayed());
		cr.Archive.click(); //Archive Option Click
		cr.Year2011.click();// Select year 2011
		//Scroll Down and Select Icc World cup 2011
		int scrollValue = 0;
		for (int i = 1; i <= 5; i++) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			    js.executeScript("window.scrollBy(0," + scrollValue + ")");
			    Thread.sleep(3000);
			    WebElement end= cr.WorldCup2011;
	            Boolean isInView = (Boolean) js.executeScript(
	            	    "var elem = arguments[0];" +
	            	    "var rect = elem.getBoundingClientRect();" +
	            	    "return (rect.top >= 0 && rect.bottom <= window.innerHeight);", 
	            	    end);
                  if (isInView) { 
                	  cr.WorldCup2011.click();
                	  Thread.sleep(3000);
                	  break;}
	            	Thread.sleep(2000);
			    scrollValue += 300; 
			    Thread.sleep(2000); }
		// Choose Team India 
		cr.selectTeam.click();
		Thread.sleep(3000);
		cr.chooseIndia.click();
	}
	@When("clicks on the required information Button")
	public void clicks_on_the_required_information_button() throws Exception {
		//ScrollDown and Click on Suitable match for information
		int scrollValue1 = 0;
		for (int i = 1; i <= 5; i++) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			    js.executeScript("window.scrollBy(0," + scrollValue1 + ")");
			    Thread.sleep(3000);
			    WebElement end= cr.selectEvent;
	            Boolean isInView = (Boolean) js.executeScript(
	            	    "var elem = arguments[0];" +
	            	    "var rect = elem.getBoundingClientRect();" +
	            	    "return (rect.top >= 0 && rect.bottom <= window.innerHeight);", 
	            	    end);
                  if (isInView) { 
                	  cr.selectEvent.click();
                	  break;}
	            	Thread.sleep(2000);
			    scrollValue1 += 600; 
			    Thread.sleep(2000); }
		//open info 
		cr.finalInfo.click();
		
	}

	@Then("user should be redirected to the Information Page")
	public void user_should_be_redirected_to_the_information_page() throws Exception {
		//WebElement Verification
		System.out.println("We are at information Page-- True OR False -->"+cr.Assertion.isDisplayed());
		//Gather Information by taking SS
		int scrollValue1 = 0;
		for (int i = 0; i <=2; i++) {
			    JavascriptExecutor js = (JavascriptExecutor) driver;
			    js.executeScript("window.scrollBy(0," + scrollValue1 + ")");
			    Thread.sleep(3000);
			    cm.takingScreenshot(driver);
			    Thread.sleep(2000);
			    scrollValue1 += 200; 
			    
				Thread.sleep(2000); }
		driver.close();
	    
	}

}
			    
			  
			    
			    
	            
			
	   
	


