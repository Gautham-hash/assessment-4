package testcases;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.TestBase;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends TestBase{
	
	LoginPage obj;
	HomePage hobj;
	@BeforeClass
	public  void LoginPage() {
		obj= new LoginPage(driver);
	}
	@Test
	public void tc001()  {
		obj.clkbttnlogin();
		obj.setUsername("gautham123");
		obj.setPassword("gautham123");
		obj.clkbtn();
		Alert alert = driver.switchTo().alert();
	    alert.accept(); 
	}
	public void tc002() {
		
		Assert.assertTrue(driver.findElement(By.xpath("//h2[@class='name']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//h3[@class='price-container']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//div[@id='more-information']")).isDisplayed());
	}

}
