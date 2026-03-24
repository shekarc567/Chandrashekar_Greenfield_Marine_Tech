package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import java.lang.reflect.Method;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import pages.LoginPage;
import utils.ConfigReader;
import utils.ExtentReportManager;
import utils.Log;

public class BaseTest {

	protected WebDriver driver;
	protected static ExtentReports extent;
	protected ExtentTest test;

	/* ================= Extent Report ================= */

	@BeforeSuite
	public void setupReport() {
		extent = ExtentReportManager.getReportsInstance();
	}

	@AfterSuite
	public void teardownReport() {
		extent.flush();
	}

	/* ================= Browser Setup ================= */

	@BeforeMethod
	public void setup(Method method) {

		Log.info("Starting WebDriver ..............");
	    
		// Initialize ExtentTest for this test method
	    test = extent.createTest(method.getName());
	    
		String browser = ConfigReader.getProperty("browser");

		switch (browser.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		default:
			throw new RuntimeException("Invalid browser name in config.properties");
		}

		driver.manage().window().maximize();
		driver.manage().timeouts()
				.implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("implicit.wait"))));
		driver.manage().timeouts()
				.pageLoadTimeout(Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("page.load.timeout"))));

		Log.info("Navigating to URL ..............");
		driver.get(ConfigReader.getProperty("app.url")); // ✅ Only navigate to URL

		// Login for all Tests
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(ConfigReader.getProperty("app.username"), ConfigReader.getProperty("app.password"));

	}

	/* ================= Browser Teardown ================= */

	@AfterMethod
	public void teardown(ITestResult result) {

		if (result.getStatus() == ITestResult.FAILURE) {
			Log.error("Test Failed : " + result.getName());

			String screenshotPath = ExtentReportManager.captureScreenshot(driver, result.getName());

			test.fail("Test Failed - Screenshot below",
					MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		}

		if (driver != null) {
			Log.info("Closing the Browser ........");
			driver.quit();
		}
	}
}
