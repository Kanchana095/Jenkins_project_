package first.jenkins.prgm.Jenkins_project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Page_file {
WebDriver driver ;
	
	public Page_file(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements( driver, this);	
	}
	
	@FindBy(id = "user-name")
	WebElement userName;
	
	@FindBy(id = "password")
	WebElement password;
	
	@FindBy(id = "login-button")
	WebElement loginBtn;
	
	@FindBy(xpath = "//h3[@data-test='error']")
	WebElement errorMsg;
	
	
	public void enterUN(String user) {
		userName 
			.sendKeys(user);
		}
	
	public void enterPswd(String pswd) {
		password.sendKeys(pswd);
	}
	
	public void loginBtn() {
		loginBtn.click();
	}
	
	public void login(String user, String pswd) {
		userName.sendKeys(user);
		password.sendKeys(pswd);
		loginBtn.click();
	}
	
	public String getError() {
		return errorMsg.getText();
	}
	
	public String gettitle() {
		return driver.getTitle();
	}
}
