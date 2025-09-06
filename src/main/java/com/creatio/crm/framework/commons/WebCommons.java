package com.creatio.crm.framework.commons;

import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import com.creatio.crm.framework.base.BasePage;
import com.creatio.crm.framework.utilities.PropUtil;

public class WebCommons {
	// This class will contain all the common methods related to Selenium web
	// automation utilities.

	public WebDriver driver = BasePage.getDriver();// get the driver instance from BasePage class
	public Properties prop = PropUtil.readData("config.properties");// read the properties file using PropUtil class

	// Common method to navigate to a URL and launch the application by verifying
	// the page title
	public void launchApplication() {
		String Url = prop.getProperty("APP_URL");
		String expectedTitle = prop.getProperty("APP_TITLE");
		driver.get(Url);
		String actualTitle = driver.getTitle();
		if (!actualTitle.equals(expectedTitle)) {
			Assert.fail("Appication launch failed, expected title: " + expectedTitle + " , but found: " + actualTitle);
		}
	}

	// Common method to scroll to a specific element
	public void scrollToElement(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	// Common method to click on an element
	public void click(WebElement element) {
		scrollToElement(element);
		element.click();
	}

	// Common method to click on an element using JavaScriptExecutor (hidden or not
	// clickable elements)
	public void jsClick(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
	}

	// Common method to perform a double click on the WebElement.
	public void doubleClick(WebElement element) {
		scrollToElement(element);
		Actions actions = new Actions(driver);
		actions.doubleClick(element).perform();
	}
}
