package fbtest;

import org.testng.Assert;
import org.testng.annotations.Test;

import fbloginpage.Login_Page;

public class TestCase1 extends LaunchandQuit
{
	@Test
	public void logintofacebook()
	{
		Login_Page l1 = new Login_Page(driver);
		l1.enterusername();
		l1.enterpassword();
		l1.buttonclick();
		
		Assert.assertEquals(driver.getTitle(), "Log in to Facebook");
	}

}
