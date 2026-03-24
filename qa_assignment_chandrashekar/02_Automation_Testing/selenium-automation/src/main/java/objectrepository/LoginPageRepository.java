package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

 
// Centralized PageFactory repository for Login Page Use @FindBy to define WebElements
 
public class LoginPageRepository {

	private WebDriver driver;

	/* ================= Constructor ================= */
	
	public LoginPageRepository(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	/* ================= Login Page WebElements ================= */

	@FindBy(xpath = "//input[@name='email']")
	public WebElement txtUsername;

	@FindBy(xpath = "//input[@name='password']")
	public WebElement txtPassword;

	@FindBy(xpath = "//button[@type='submit']")
	public WebElement btnLogin;
	
	@FindBy(xpath = "//span[normalize-space()='Report']")
	public WebElement clickOnReport;
	
	@FindBy(xpath = "//span[normalize-space()='VIEW REPORTS']")
	public WebElement clickOnViewReports;

	@FindBy(xpath = "//span[normalize-space()='1W']")
	public WebElement clickOn1Week;
}
