package com.creatio.crm.framework.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BasePage {
	// This class will contain all the common methods related to browser setup and
	// browser driver configurations.
	private static WebDriver driver = null;

	// Common method to setup driver/browser session
	@BeforeMethod(alwaysRun = true)
	@Parameters("BROWSER")
	public void setupBrowser(String browserName) {
		if (browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browserName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browserName.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			Assert.fail("Invalid browser name, Please pass the correct browser name");
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();

	}

	// Common method to teardown driver/browser session
	@AfterMethod (alwaysRun =true)
	public void tearDownBrowser() {
		if (driver != null) {
			driver.quit();
		}

	}

	// Common method to get driver/browser instance
	public static WebDriver getDriver() {

		return driver;
	}
	// Common method to set driver/browser instance
	public static void setdriver(WebDriver driver) {
		BasePage.driver = driver;
	}
}