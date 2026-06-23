package pageObject;

import org.openqa.selenium.*;

public class HomePage {
	WebDriver driver;
	 
	
	By searchcity = By.id("autoComplete__header");
	By datePicker=By.xpath("//div[@class=\"headerSearchWidget__comp headerSearchWidget__dateRangePicker headerSearchWidget__inDateRangePicker\"]");
	By dateCheckin=By.xpath("//span[text()=\"25\"]");
	By dateCheckout=By.xpath("//span[text()=\"28\"]");
	By searchBtn = By.xpath("//button[@class=\"u-textCenter searchButton searchButton--header\"]");
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getSearchcity() {
		return driver.findElement(searchcity);
	}

	public WebElement getDatePicker() {
		return driver.findElement(datePicker);
	}

	public WebElement getDateCheckin() {
		return driver.findElement(dateCheckin);
	}

	public WebElement getDateCheckout() {
		return driver.findElement(dateCheckout);
	}

	public WebElement getSearchBtn() {
		return driver.findElement(searchBtn);
	}
	
	
	

}
