package rahulshettyacademy.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshetty.testcomponents.BaseTest;
import rahulshettyacademy.pageobject.CartPage;
import rahulshettyacademy.pageobject.CheckoutPage;
import rahulshettyacademy.pageobject.ConfirmationPage;
import rahulshettyacademy.pageobject.LandingPage;
import rahulshettyacademy.pageobject.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest{
	@Test(groups= {"ErrorHandling"})
	public void LoginErrorValidation(){
		
		String productName="ZARA COAT 3";
		 landingPage.loginApplication("akki.akhila0112@gmail.com","Akhila@1111");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
		
	}
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException {
		//public static void main(String[] args) throws InterruptedException, IOException {
			String productName="ZARA COAT 3";
			//WebDriver driver=new ChromeDriver();
		//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//	driver.manage().window().maximize();
		//	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		LandingPage landingPage=launchApplication();
			//LandingPage landingPage=new LandingPage(driver);
		//	landingPage.goTo();
			ProductCatalogue productCatalogue= landingPage.loginApplication("akki.akhila0112@gmail.com","Akhila@0112");
			List<WebElement>products=productCatalogue.getProductList();
			productCatalogue.addProductToCart(productName);
			CartPage cartPage=productCatalogue.goToCartPage();
			Boolean match=cartPage.VerifyProductDisplay("ZARA COAT 33");
			Assert.assertFalse(match);
			
		}}


