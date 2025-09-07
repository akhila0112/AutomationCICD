package rahulshettyacademy.tests;

import static org.testng.Assert.assertTrue;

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
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import rahulshetty.testcomponents.BaseTest;
import rahulshettyacademy.pageobject.CartPage;
import rahulshettyacademy.pageobject.CheckoutPage;
import rahulshettyacademy.pageobject.ConfirmationPage;
import rahulshettyacademy.pageobject.LandingPage;
import rahulshettyacademy.pageobject.OrderPage;
import rahulshettyacademy.pageobject.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
	String productName="ZARA COAT 3";

@Test
 public void submitOrder() throws IOException, InterruptedException {
	//public static void main(String[] args) throws InterruptedException, IOException {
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
		Boolean match=cartPage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutPage=cartPage.goToCheckout();
		checkoutPage.selectCountry("India");
		ConfirmationPage confirmationPage=checkoutPage.submitOrder();
		//JavascriptExecutor js = (JavascriptExecutor) driver;

		String confirmMessage=confirmationPage.getConfirmationMessage();

		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
@Test(dependsOnMethods= {"submitOrder"})
public void OrderHistory() {
	ProductCatalogue productCatalogue= landingPage.loginApplication("akki.akhila0112@gmail.com","Akhila@0112");
	OrderPage orderPage=productCatalogue.goToOrderPage();
	Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
	
}
}
/*		/LandingPage landingPage=launchApplication();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		LandingPage landingpage=new LandingPage(driver);
		landingpage.goTo();
		ProductCatalogue productCatalogue=landingpage.loginApplication("akki.akhila0112@gmail.com","Akhila@0112");
		//ProductCatalogue productCatalogue=new ProductCatalogue(driver);
		List<WebElement>products =productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		
		CartPage cartPage=productCatalogue.goToCartPage();
		Boolean match=cartPage.VerifyProductDisplay(productName);
		CheckoutPage checkoutpage=cartPage.goToCheckout();
		checkoutpage.selectCountry("India");
		ConfirmationPage confirmationpage=checkoutpage.submitOrder();
		String  confirmMessage= confirmationpage.getConfirmationMessage();
	//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		//driver.findElement(By.xpath("(//button[contains(@class, 'ta-item')])[2]")).click();
		//driver.findElement(By.cssSelector(".btnn.action__submit")).click();
		WebElement e = driver.findElement(By.cssSelector(".btnn"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].click(0);", e);



		//String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();

		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

		
	}

}*/
