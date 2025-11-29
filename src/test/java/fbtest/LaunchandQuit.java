package fbtest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class LaunchandQuit 
{
	WebDriver driver;
	@BeforeMethod
	public void launchbrowser()
	{
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		
	}
	@AfterMethod
	public void quitbrowser() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}

}
