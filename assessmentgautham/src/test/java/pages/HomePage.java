package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends LoginPage{
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
		
		public void prdct() {
			WebElement nokia=driver.findElement(By.xpath("//*[@id=\"tbodyid\"]/div[1]/div/div/h4/a"));
			nokia.click();
		}
		
		public void addtocart() {
			WebElement cart=driver.findElement(By.xpath("//a[@class='btn btn-success btn-lg']"));
			cart.click();
		}
		
		
}
