package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import objectrepository.LoginPageRepository;
import utils.ConfigReader;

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

	public void login(String username, String password) {
		System.out.println("Title of the Page is :-  ");

//Login Creds are being picked up in BaseTest.java class to make it common for all tests
	}
}
