package companies;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class CapgeminiTest {
	
	@Test
	public void launch() 
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.capgemini.com/in-en/");
		Reporter.log("Capgemini Launched", true);
	}

}
