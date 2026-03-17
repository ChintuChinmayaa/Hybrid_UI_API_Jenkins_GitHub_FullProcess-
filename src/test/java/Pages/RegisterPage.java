package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
	WebDriver driver;

	public RegisterPage(WebDriver driver)
	{

	this.driver=driver;

	}

	By myAccount=By.xpath("//span[text()='My Account']");

	By register=By.linkText("Register");

	By firstname=By.id("input-firstname");

	By lastname=By.id("input-lastname");

	By email=By.id("input-email");

	By password=By.id("input-password");

	By privacy=By.name("agree");

	By continueBtn=By.xpath("//button[text()='Continue']");


	public void registerUser(
	String fname,
	String lname,
	String emailId,
	String pass)
	{

	driver.findElement(myAccount).click();

	driver.findElement(register).click();

	driver.findElement(firstname).sendKeys(fname);

	driver.findElement(lastname).sendKeys(lname);

	driver.findElement(email).sendKeys(emailId);

	driver.findElement(password).sendKeys(pass);

	driver.findElement(privacy).click();

	driver.findElement(continueBtn).click();

	}

	}

