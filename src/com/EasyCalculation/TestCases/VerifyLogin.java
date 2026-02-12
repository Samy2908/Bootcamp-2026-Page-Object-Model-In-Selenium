package com.EasyCalculation.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.EasyCalculation.Pages.LoginEasyCal;

import library.Reusability;
import utility.HelperClass;

public class VerifyLogin {
public WebDriver driver;

@Test
public void CheckValidUser() {
	WebDriver driver = HelperClass.startBrowser("chrome", "https://www.login.hiox.com/login?referrer=easycalculation.com");
	Reusability.capturedScreenshots(driver, "Step 1. Login to the Application");
	
	LoginEasyCal loginPageEasyCal = PageFactory.initElements(driver, LoginEasyCal.class);
	loginPageEasyCal.login_EasyCal("9740673180", "raghubn@123");
	
	Reusability.capturedScreenshots(driver, "Step 2. Logout of the Application");
}
}



// create a maven Project using page object model create test script for a login page
// take screenshot for login and logout
// Push code to git
// Execute pom.xml File through countinous integration through jenkins 
// Create allure reports, Html reports and test analyze results 