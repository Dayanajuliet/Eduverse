package Eduverse;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Login {
	WebDriver driver= new ChromeDriver();
	
	@Test
	void Loginwithcorrectcredentials()
	{
	System.out.println("Login with correct data");	
	
	WebDriver driver= new ChromeDriver();
	driver.get("https://acme.preprod.eduverse.vision/");
	//driver.findElement(By.className("btn-primary mb-3")).click();
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement login = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/app-root/abp-dynamic-layout/abp-layout-empty/app-pre-login/div/div/div/div/a")));
	login.click();
	
	//driver.findElement(By.id("LoginInput_UserNameOrEmailAddress")).sendKeys("learner@eduverse.vision");
	WebElement username=driver.findElement(By.id("LoginInput_UserNameOrEmailAddress"));
	Scanner scanner=new Scanner(System.in);
	System.out.println("Enter username");
	String user = scanner.next();
	username.sendKeys(user);
	scanner.close();


	driver.findElement(By.id("password-input")).sendKeys("Testing&EduVerse@2025");
	
	driver.findElement(By.className("btn-primary")).click();
	
	}
	
	
	@Test
	void Homepage()
	{
		driver.get("https://acme.preprod.eduverse.vision/");
	
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement login = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/app-root/abp-dynamic-layout/abp-layout-empty/app-pre-login/div/div/div/div/a")));
		login.click();
		
		driver.findElement(By.id("LoginInput_UserNameOrEmailAddress")).sendKeys("dayana.hirudhayarajhan@eduverse.vision");
	
		driver.findElement(By.id("password-input")).sendKeys("Testing&EduVerse@2025");
		
		driver.findElement(By.className("btn-primary")).click();
		System.out.println("Homepage");	
		//driver.findElement(By.xpath("//*[@id=\"lpx-wrapper\"]/div[2]/div[2]/div/app-home/abp-page/div[2]/div[3]/div/app-generic-card/div/div/app-badge/div")).click();
		
		
		WebDriverWait homewait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement login1 = homewait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"lpx-wrapper\"]/div[2]/div[2]/div/app-home/abp-page/div[2]/div[3]/div/app-generic-card/div/div/app-badge/div")));
		login1.click();
	}
	
	@Test
	void cohort()
	{
		
		System.out.println("cohort");	
		driver.get("https://acme.preprod.eduverse.vision/");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement login = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/app-root/abp-dynamic-layout/abp-layout-empty/app-pre-login/div/div/div/div/a")));
		login.click();
		
		driver.findElement(By.id("LoginInput_UserNameOrEmailAddress")).sendKeys("dayana.hirudhayarajhan@eduverse.vision");
	
		driver.findElement(By.id("password-input")).sendKeys("Testing&EduVerse@2025");
		
		driver.findElement(By.className("btn-primary")).click();
		
		WebDriverWait homewait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement login1 = homewait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"lpx-wrapper\"]/div[2]/div[2]/div/app-home/abp-page/div[2]/div[3]/div/app-generic-card/div/div/app-badge/div")));
		login1.click();
		
	
		WebElement cohort = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class, 'card') and contains(@class, 'pointer')]")));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cohort);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cohort);

		//overlay or another layer covering it
		WebDriverWait dropdown = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement persona = dropdown.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a#dropdownMenuLink")));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", persona);
		
		
		WebElement addisonDiv = driver.findElement(By.xpath("//div[@class='persona-name' and normalize-space(text())='Addison']"));
		addisonDiv.click();
		
		WebElement prepareconvo = driver.findElement(By.xpath("//span[contains(@class, 'desktop-link-small') and contains(text(), 'Prepare For Your Conversation')]"));
		prepareconvo.click();
		
		
		
		
		
	}
	}
	


