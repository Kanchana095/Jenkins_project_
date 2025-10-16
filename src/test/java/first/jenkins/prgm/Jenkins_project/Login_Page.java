package first.jenkins.prgm.Jenkins_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.selenium.POM.Page_files;

public class Login_Page {
	WebDriver driver;
	Page_files loginP;
	
	@BeforeMethod
	void setUp() {
		driver  = new ChromeDriver();
		loginP  = new Page_files(driver);
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com");
	}
	
	@Test
	 void ValidLogin() {
		loginP.login("standard_user",  "secret_sauce");
		String backpack = driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
		Assert.assertEquals( backpack, "Sauce Labs Backpack" );
		
	}
	
	@Test
	void inValidLoginwithoutUN() {
		loginP.enterPswd("hjsfjs");
		loginP.loginBtn();
		Assert.assertEquals(loginP.getError(), "Epic sadface: Username is required");
	}
	
	@Test(dataProvider = "data")
	void loginTest(String user, String pswd) {
		loginP.login(user, pswd);
		String prdname = driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
		Assert.assertEquals(prdname, "Sauce Labs Backpack");
	}
	
	@AfterMethod
	void tearDown() {
		driver.quit();
	}
	
}
