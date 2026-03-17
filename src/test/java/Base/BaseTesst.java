package Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import Utils.ConfigReader;
import Utils.ExtentManager;
import io.restassured.RestAssured;

public class BaseTesst {
	public WebDriver driver;

	public ExtentReports extent;

	public ExtentTest test;


	@BeforeSuite

	public void setupReport()

	{

	extent=ExtentManager.getInstance();

	}


	@BeforeClass

	public void setup()

	{

	driver=new ChromeDriver();

	driver.manage().window().maximize();

	driver.manage().timeouts()
	.implicitlyWait(Duration.ofSeconds(10));

	driver.get(ConfigReader.getProperty("baseURL"));


	RestAssured.baseURI=
	ConfigReader.getProperty("apiURL");

	}


	@AfterClass

	public void teardown()

	{

	driver.quit();

	}


	@AfterSuite

	public void flushReport()

	{

	extent.flush();

	}

}
