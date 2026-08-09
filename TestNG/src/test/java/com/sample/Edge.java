package com.sample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Edge {

	
	
@Test
	public void edge() {
	 System.setProperty( "webdriver.edge.driver","E:\\Eclipseide\\eclipse-workspace\\SeleniumProject\\Driver\\msedgedriver.exe" );
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		
	}
}
