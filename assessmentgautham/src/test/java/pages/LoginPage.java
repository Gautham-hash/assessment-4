package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
	
	WebDriver driver;
	WebDriver wait;
	
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
		
	public void clkbttnlogin() {
		WebElement lgin=driver.findElement(By.xpath("//a[@id='login2']"));
		lgin.click();
	}
	
	public void setUsername(String uname) {
		WebElement uname1=driver.findElement(By.xpath("//input[@id='loginusername']"));
		uname1.sendKeys(uname);
	}
	public void setPassword(String passw) {
		WebElement passw1=driver.findElement(By.xpath("//input[@id='loginpassword']"));
		passw1.sendKeys(passw);
	}
	public void clkbtn() {
		WebElement lgn=driver.findElement(By.xpath("//button[@onclick='logIn()']"));
		lgn.click();
	}
	
		
	}

		
	

