package com.qa.testngdemo;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;

public class SeleniumTestNGDemo extends BaseTest{
  @Test (priority=1)
  public void f() {
	  driver.manage().timeouts().implicitlyWait(33, TimeUnit.SECONDS);
	  driver.manage().window().maximize();
		String search_text = "Buscar con Google";
	    
		WebElement search_button = driver.findElement(By.name("btnK"));

	    String text = search_button.getAttribute("value");

	    Assert.assertEquals(text, search_text, "Text not found!");
  }
  

}
