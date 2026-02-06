package com.qa.testngdemo;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BaseTest {
	WebDriver driver;
	
	@BeforeSuite
	public void setUp() {
	//Setup the Browser
	WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();
	}
	
	@BeforeTest
	public void goToGoogle() {
	driver.get("https://www.google.com");
	}
	
	@AfterTest
	public void tearDown() {
	driver.quit(); 
	}

}
