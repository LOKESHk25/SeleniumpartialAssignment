package FlipkartLinktest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class partiallinktest {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
        try {
            driver.findElement(By.xpath("//span[contains(text(),'✕')]")).click();
        } catch (Exception e) {
            System.out.println("Popup not displayed.");
        }
		driver.findElement(By.partialLinkText("Electronics")).click();
		
	}

}
