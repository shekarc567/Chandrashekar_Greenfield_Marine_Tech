package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

import utils.ConfigReader;
import utils.ExtentReportManager;
import utils.Log;

public class LoginTest extends BaseTest {

	@Test
	public void testValidLogin() {

		//Fetching Credential from config.properties
		String username = ConfigReader.getProperty("app.username");
		String password = ConfigReader.getProperty("app.password");

		Log.info("Started Valid Login Test");
		test = ExtentReportManager.createTest("Valid Login Test - Username: " + username);

		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(username, password);
		
		String Title = driver.getTitle();
		System.out.println("Title of the Page is :-  "+Title);
		
		Assert.assertEquals(Title, "Shiparc.AI", "Login failed or title mismatch");
		test.pass("Login successful for user: " + username);
		
		loginPage.navigateToReports();
	}
}
