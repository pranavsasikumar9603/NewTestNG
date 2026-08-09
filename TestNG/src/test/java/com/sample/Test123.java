package com.sample;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Test123 {

		
		public static WebDriver driver;
		public static Wait wait;
		public static SoftAssert soft;
		
	@DataProvider(name = "data")
	public Object[][] getDataProvider(){
		return new Object[][] {{"Pranav"}};
	}
	
@DataProvider(name ="data1")
public Object[][] getdataProvider1(){
	return new Object[][] {{"sasi kumar"}};
}
		
		
		@AfterClass
		public static void closeApplication(){
			
			driver.quit();			
			soft.assertAll();
		}
		
		@BeforeMethod public void beforeMethod(){
			
			System.out.println("Before Method");
			
		}
		
	@AfterMethod public void afterMethod(){
			
			System.out.println("After Method");
			
		}
	@Parameters({"browser"})
	@BeforeClass
		public void method1(String param) {
		
		
//		switch(param) {
//		case "chrome":
//			WebDriverManager.chromedriver().setup();
//			driver = new ChromeDriver();
//			break;
//		case "edge":
//			 System.setProperty( "webdriver.edge.driver","E:\\Eclipseide\\eclipse-workspace\\SeleniumProject\\Driver\\msedgedriver.exe" );
//			driver = new EdgeDriver();
//			break;
//			
//			default:
//				WebDriverManager.chromedriver().setup();
//				driver = new ChromeDriver();
//				driver.manage().window().maximize();
//				driver.get("https://www.facebook.com");
//				soft = new SoftAssert();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//				wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//				break;
//				}
		if(param.equalsIgnoreCase("chrome")) {
			
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}
		else if(param.equalsIgnoreCase("edge")) {
			
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			
//			 System.setProperty( "webdriver.edge.driver","E:\\Eclipseide\\eclipse-workspace\\SeleniumProject\\Driver\\msedgedriver.exe" );
//			driver = new EdgeDriver();
		}
			driver.manage().window().maximize();
			driver.get("https://www.facebook.com");
			soft = new SoftAssert();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		}
	@Test(priority = 2, groups = {"sanity", "regression"})
		public void createNewAccount() {
			
			WebElement create_account = driver.findElement(By.xpath("//span[text()='Create new account']"));
			wait.until(ExpectedConditions.elementToBeClickable(create_account));
			Assert.assertTrue(false);
//			soft.assertTrue(false, "Element not found"+create_account.getText());
			create_account.click();
}
	@Test(priority = 3,dataProvider = "data", groups = "sanity")

		public void enterFirstName(String d) {
			WebElement first_name = driver.findElement(By.xpath("//label[text()='First name']/preceding-sibling::input"));
			wait.until(ExpectedConditions.elementToBeClickable(first_name));
			first_name.sendKeys(d);
			String domAttribute = first_name.getDomAttribute("Value");
//			Assert.assertEquals("Pranav",domAttribute );
//			System.out.println("Assertion Passed");
			}
	@Test(priority = 4,dataProvider ="data1", groups = "sanity")

		public void enterLastName(String e) {
			WebElement last_name = driver.findElement(By.xpath("//label[text()='Surname']/preceding-sibling::input"));
			wait.until(ExpectedConditions.elementToBeClickable(last_name));
			last_name.sendKeys(e);
}
	@Test(priority = 5,groups = "regression")

		public void days() {
			WebElement day = driver.findElement(By.xpath("//span[text()='Day']/parent::div"));
			wait.until(ExpectedConditions.elementToBeClickable(day));
			day.click();
			WebElement date = driver.findElement(By.xpath("//div[text()='9']"));
			wait.until(ExpectedConditions.elementToBeClickable(date));
			date.click();
		}
	@Test(priority = 6, groups = "regression")

		public void months() {
			WebElement month = driver.findElement(By.xpath("//span[text()='Month']/parent::div"));
			wait.until(ExpectedConditions.elementToBeClickable(month));
			month.click();
			WebElement mon = driver.findElement(By.xpath("//div[text()='June']"));
			wait.until(ExpectedConditions.elementToBeClickable(mon));
			mon.click();
		}
	@Test(priority = 7, groups = "regression")

		public void years() {
			WebElement year = driver.findElement(By.xpath("//span[text()='Year']/parent::div"));
			wait.until(ExpectedConditions.elementToBeClickable(year));
			year.click();
			WebElement yr = driver.findElement(By.xpath("//div[text()='2003']"));
			wait.until(ExpectedConditions.elementToBeClickable(yr));
			yr.click();
}
	@Parameters({"gender","gender1"})
	@Test(priority = 8, groups = "regression")

		public void genders(@Optional("Custom") String name,@Optional ("Custom") String name1) {
			
			WebElement gender = driver.findElement(By.xpath("//span[text()='Select your gender']/parent::div"));
			wait.until(ExpectedConditions.elementToBeClickable(gender));
			gender.click();
			WebElement gen = driver.findElement(By.xpath("//div[text()='"+name1+"']"));
			wait.until(ExpectedConditions.elementToBeClickable(gen));
			gen.click();
			}
@Test(priority = 9, enabled = false, groups = "regression")
		
		public void newEmail() {
			
			WebElement newemail = driver.findElement(By.xpath("//label[text()='Mobile number or email address']/preceding-sibling::input"));
			wait.until(ExpectedConditions.elementToBeClickable(newemail));
			newemail.sendKeys("sasipranav96@gmail.com");	
			}
	
@Test(priority = 10, groups = "regression")

		public void newPassword() {
			
			WebElement passkey = driver.findElement(By.xpath("//input[@type='password']"));
			wait.until(ExpectedConditions.elementToBeClickable(passkey));
			passkey.sendKeys("Sphdgdhdg@1234");	
			}

}




