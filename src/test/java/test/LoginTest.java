package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test
	
	public void testValidlogin() {
		
		
		LoginPage lgnpge = new LoginPage(driver);
		
		lgnpge.enterUsername("admin@yourstore.com");
		lgnpge.enterPassword("admin");
		lgnpge.clickLoginbtn();
		String title=driver.getTitle();
		
		System.out.println(title);
		
		
		//Assert.assertEquals(title,);
	}
	
	

}
