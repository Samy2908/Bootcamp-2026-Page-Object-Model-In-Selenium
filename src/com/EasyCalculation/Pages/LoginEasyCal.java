package com.EasyCalculation.Pages; // page object stored in Page class.

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginEasyCal {
WebDriver driver;

public LoginEasyCal(WebDriver driver) {
	this.driver = driver;
}

@FindBy(id = "lgo_email")
WebElement email;

@FindBy(name = "log_password")
WebElement password;

@FindBy(xpath = "//input[contains(@name,'log_submit')]")
WebElement loginbtn;

//create Method

public void login_EasyCal(String uname, String pass) {
	email.sendKeys(uname);
	password.sendKeys(pass);
	loginbtn.click();
}
}
