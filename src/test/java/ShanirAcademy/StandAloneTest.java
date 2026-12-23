package ShanirAcademy;

import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {
	
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/");
														 
		driver.findElement(By.id("userEmail")).sendKeys("vem814@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Shashank@123");
															
		
		driver.findElement(By.id("login")).click();
		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod = products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase("ZARA COAT 3")).findFirst().orElse(null);
		System.out.println(prod.getText());
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		
		
		
//		Adding new Steps
//		Add few more steps to the exixsting code
		
//		List<WebElement> pp = driver.findElements(By.cssSelector(".mb-3"));
//		WebElement a =pp.stream().filter(p-> p.findElement(By.cssSelector(".card-body div div[class='text-muted']")).getText().equalsIgnoreCase("$ 11500")).findFirst().orElse(null);
//		System.out.println(a);
	}
	
	@Test
	public void elementOne()
	{
		System.out.println("one");
	}
	
	@Test
	public void elementTwo()
	{
		System.out.println("Two");
	}
	
	@Test
	public void elementThree()
	{
		System.out.println("Three");
	}
	
	@Test
	public void elementGitStuff()
	{
		System.out.println("From GitStuff");
	}

}
