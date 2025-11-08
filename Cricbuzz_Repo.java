package Repositiry;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cricbuzz_Repo {
	WebDriver driver;
	
	// Constructor
	public Cricbuzz_Repo(WebDriver driver) {
	    this.driver = driver;
	    PageFactory.initElements(driver, this); // Initialize all @FindBy elements
	}

	//Define web elements using @FindBy

	@FindBy(xpath = "//div[@class=\"w-full mb-[5px] wb:block hidden\"]/div/div[3]/a")
	public WebElement Archive;

	@FindBy(xpath = "//a[@href=\"/cricket-scorecard-archives/2011\"]")
	public WebElement Year2011;

	@FindBy(xpath = "//span[text()=\"ICC World Cup 2011\"]")
	public WebElement WorldCup2011;

	@FindBy(xpath = "(//div[@class=\"flex gap-3\"]/div/div/span)[1]")
	public WebElement selectTeam;

	@FindBy(xpath = "//div[text()=\"INDIA\"]")
	public WebElement chooseIndia;

	@FindBy(xpath = "(//div[@class=\"flex justify-between items-center\"])[10]/span")
	public WebElement selectEvent;

	@FindBy(xpath = "(//div[@class=\"bg-white\"]/nav/a)[1]")
	public WebElement finalInfo;
	
	@FindBy(xpath = "//main[@class=\"min-h-container\"]/div/div/div[2]/div[2]/a")
	public WebElement Assertion;
	
	



		

}
