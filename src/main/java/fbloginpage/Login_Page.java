package fbloginpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page 
{
	WebDriver driver;
	@FindBy(xpath="//input[@id='email']")
	WebElement username;
	
	@FindBy(xpath="//input[@id='pass']")
	WebElement password;
	
	@FindBy(xpath="//button[@name='login']")
	WebElement click;
	
	public void enterusername()
	{
		username.sendKeys("abc@hmail.com");
	}
	public void enterpassword()
	{
		password.sendKeys("7645562726");
	}
	public void buttonclick()
	{
		click.click();
	}
	
	
	public Login_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

}
