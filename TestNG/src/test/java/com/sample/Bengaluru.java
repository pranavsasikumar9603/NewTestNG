package com.sample;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Bengaluru {
	
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static Robot robot;
	
@BeforeClass
	public static void setup() throws AWTException {
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/");
		robot = new Robot();
		
		
	}
	@Test(priority ='1')
	public void searchfrom() throws InterruptedException {
		
		wait = new WebDriverWait(driver,Duration.ofSeconds(30));

		WebElement fromclick = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='inputAndSwapWrapper___f9956b']")));
		fromclick.click();
		
		WebElement frominput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='srcinput']")));
		frominput.sendKeys("Chennai");
		
		Thread.sleep(3000);
					
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	

	}
	
	@Test(priority ='2', dependsOnMethods = "searchfrom")
	
	public void toPlace() throws InterruptedException {
		
		wait = new WebDriverWait(driver,Duration.ofSeconds(30));

				
		WebElement toclick = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
		toclick.click();
		
		WebElement toinput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='destinput']")));
		toinput.sendKeys("Bengaluru");
		
		Thread.sleep(3000);
						
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		WebElement todayclick = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Search for Today']")));
		todayclick.click();
			
	}
	@Test(priority ='3', dependsOnMethods = "toPlace")
	public void selectbus() throws InterruptedException {
		
		wait = new WebDriverWait(driver,Duration.ofSeconds(40));
						
		String windowHandle = driver.getWindowHandle();
	int oldwindows = driver.getWindowHandles().size();
	
	System.out.println(oldwindows);
	
//	try { wait.until(ExpectedConditions.numberOfWindowsToBe(oldwindows));
//	
//	for(String win : driver.getWindowHandles()) {
//		
//		if(!win.equals(windowHandle)) {
//			driver.switchTo().window(win);
//		}
//	}
//	
//	}
//	
//	catch(Exception e) {
//		
//	driver.switchTo().window(windowHandle);
//	
//	}
		
		WebElement bus = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='travelsName___b53e90'])[1]")));
		bus.click();
		
		WebElement seat = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span#U13")));
		seat.click();
		
	}
	
	@Test(priority = '4', dependsOnMethods = "selectbus")
	public void selectBoardingDropingPoints(){
		
		wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		
		WebElement select = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Select boarding & dropping points']")));
		select.click();
		
		WebElement boarding = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Poonamalle KFC')]")));
		boarding.click();
		
		WebElement droping = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Majestic Terminal 3')]")));
		droping.click();
		
		
		
		
	}

}