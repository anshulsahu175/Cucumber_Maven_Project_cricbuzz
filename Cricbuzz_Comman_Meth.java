package Comman_Methods;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Cricbuzz_Comman_Meth {
	
WebDriver driver;
	
	//Browser launch
	public WebDriver launchChrome() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\OneDrive\\Documents\\Onedrive Data\\Desktop\\Automation\\SeleniumAutomation\\lib\\chromedriver-win64\\chromedriver.exe" );
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		options.addArguments("--disable-extensions");
		options.addArguments("--start-maximized");
		 driver = new ChromeDriver(options);

		Thread.sleep(4000);
		return driver;}
	
	//Application Launch
	public void launchApplication(WebDriver driver) throws Exception
	{
		driver.get("https://www.cricbuzz.com/");
		Thread.sleep(2000);
	}
	
	
	//Taking Screenshot
	public void takingScreenshot(WebDriver driver) throws Exception
	{
		TakesScreenshot scrshot = (TakesScreenshot) driver;
        File srcFile = scrshot.getScreenshotAs(OutputType.FILE);
        String  timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd_mm_yyyy_ss"));
        Path destPath = Paths.get("screenshotcricbuzz", "File"+timestamp + ".png");
        Files.createDirectories(destPath.getParent());
        Files.copy(srcFile.toPath(), destPath);
	}
	

}
