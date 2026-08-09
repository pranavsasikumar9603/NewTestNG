package com.sample;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

//BeforeSuite
//BeforeTest
//BeforeClass
//BeforeMethod
//Test
//AfterMethod
//AfterClass
//AfterTest
//AfterSuite

public class NewFacebook {

		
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
		@BeforeSuite
		
		public void beforesuite() {
			System.out.println("Before Suite");
		}
		
		@AfterSuite
		public void aftersuite() {
			System.out.println("After Suite");
		}
		
		@BeforeTest
		
		public void beforeTest() {
			System.out.println("Before test");
		}
		@AfterTest
		public void afterTest() {
			System.out.println("After test");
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
	@BeforeClass
		public void method1() {
			
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.facebook.com");
			soft = new SoftAssert();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		}
	@Test(priority = 2)
		public void createNewAccount() {
			
			WebElement create_account = driver.findElement(By.xpath("//span[text()='Create new account']"));
			wait.until(ExpectedConditions.elementToBeClickable(create_account));
			soft.assertTrue(false, "Element not found"+create_account.getText());
			create_account.click();
}
	@Test(priority = 3, dependsOnMethods = "createNewAccount", dataProvider = "data")

		public void enterFirstName(String d) {
			WebElement first_name = driver.findElement(By.xpath("//label[text()='First name']/preceding-sibling::input"));
			wait.until(ExpectedConditions.elementToBeClickable(first_name));
			first_name.sendKeys(d);
			String domAttribute = first_name.getDomAttribute("Value");
//			Assert.assertEquals("Pranav",domAttribute );
//			System.out.println("Assertion Passed");
			}
	@Test(priority = 4, dependsOnMethods = "createNewAccount", dataProvider ="data1")

		public void enterLastName(String e) {
			WebElement last_name = driver.findElement(By.xpath("//label[text()='Surname']/preceding-sibling::input"));
			wait.until(ExpectedConditions.elementToBeClickable(last_name));
			last_name.sendKeys(e);
}
	@Test(priority = 5, dependsOnMethods = "createNewAccount")

		public void days() {
			WebElement day = driver.findElement(By.xpath("//span[text()='Day']/parent::div"));
			wait.until(ExpectedConditions.elementToBeClickable(day));
			day.click();
			WebElement date = driver.findElement(By.xpath("//div[text()='9']"));
			wait.until(ExpectedConditions.elementToBeClickable(date));
			date.click();
		}
	@Test(priority = 6, dependsOnMethods = "createNewAccount")

		public void months() {
			WebElement month = driver.findElement(By.xpath("//span[text()='Month']/parent::div"));
			wait.until(ExpectedConditions.elementToBeClickable(month));
			month.click();
			WebElement mon = driver.findElement(By.xpath("//div[text()='June']"));
			wait.until(ExpectedConditions.elementToBeClickable(mon));
			mon.click();
		}
	@Test(priority = 7, dependsOnMethods = "createNewAccount")

		public void years() {
			WebElement year = driver.findElement(By.xpath("//span[text()='Year']/parent::div"));
			wait.until(ExpectedConditions.elementToBeClickable(year));
			year.click();
			WebElement yr = driver.findElement(By.xpath("//div[text()='2003']"));
			wait.until(ExpectedConditions.elementToBeClickable(yr));
			yr.click();
}
	@Test(priority = 8, dependsOnMethods = "createNewAccount")

		public void genders() {
			
			WebElement gender = driver.findElement(By.xpath("//span[text()='Select your gender']/parent::div"));
			wait.until(ExpectedConditions.elementToBeClickable(gender));
			gender.click();
			WebElement gen = driver.findElement(By.xpath("//div[text()='Male']"));
			wait.until(ExpectedConditions.elementToBeClickable(gen));
			gen.click();
			}
@Test(priority = 9, dependsOnMethods = "createNewAccount", enabled = false)
		
		public void newEmail() {
			
			WebElement newemail = driver.findElement(By.xpath("//label[text()='Mobile number or email address']/preceding-sibling::input"));
			wait.until(ExpectedConditions.elementToBeClickable(newemail));
			newemail.sendKeys("sasipranav96@gmail.com");	
			}
	
@Test(priority = 10, dependsOnMethods = "createNewAccount", invocationCount = 2)

		public void newPassword() {
			
			WebElement passkey = driver.findElement(By.xpath("//input[@type='password']"));
			wait.until(ExpectedConditions.elementToBeClickable(passkey));
			passkey.sendKeys("Sphdgdhdg@1234");	
			}

}




