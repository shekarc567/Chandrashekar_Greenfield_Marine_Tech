package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;

import objectrepository.LoginPageRepository;
import utils.ConfigReader;
import utils.Log;
import java.lang.Thread;


public class LoginPage {

	private LoginPageRepository repo;
	private WebDriver driver;
	private WebDriverWait wait;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.repo = new LoginPageRepository(driver); // Initialize PageFactory elements
		this.wait = new WebDriverWait(driver,
				Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("explicit.wait"))));
	}

	public void enterUsername(String username) {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;

	    // Scroll down by 300 pixels
	    js.executeScript("window.scrollBy(0, 300);");

	    // Optional small wait for smooth scroll
	    try {
	        Thread.sleep(5000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }

	    // Wait until clickable
	    wait.until(ExpectedConditions.elementToBeClickable(repo.txtUsername));

	    repo.txtUsername.clear();
		repo.txtUsername.sendKeys(username);
	}

	public void enterPassword(String password) {
		repo.txtPassword.clear();
		repo.txtPassword.sendKeys(password);
	}

	public void clickLogin() {
	    repo.btnLogin.click();
	}
	
	
	public void login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		clickLogin();
		System.out.println("Title of the Page is :-  ");
	}

	/* ================= Actions ================= */
	
	public void clickOnReportLHSMenu() {
		Log.info("Clicking on ReportLHS Menu");
		repo.clickOnReport.click();
	}

	public void clickOnViewReportsButton( ) {
		Log.info("Clicking on ViewReportsButton");
		repo.clickOnViewReports.click();
	}
	
	public void clickOnclick1WeekButton( ) {
		Log.info("Clicking on 1WeekButton ");
		repo.clickOn1Week.click();
	}

	/* ================= Business Methods ================= */

	public void navigateToReports() {
		clickOnReportLHSMenu();
		clickOnViewReportsButton();
		clickOnclick1WeekButton();
	}

}
