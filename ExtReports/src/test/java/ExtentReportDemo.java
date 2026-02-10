import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportDemo {

	ExtentReports extent;
	
	@BeforeTest
	public void config() {
		
		String pathproperty="C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\ExtendReports\\src\\test\\resources\\reports";
	//	String path=System.getProperty(pathproperty);
	ExtentSparkReporter reporter= new ExtentSparkReporter(pathproperty);
		reporter.config().setReportName("Mobile Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
		extent= new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "MF");
	}
	
	@Test
	public void initialDemo() {
		extent.createTest("initialDemo");
	//	System.setProperty("webdriver.chrome.driver", "c://chromdriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.google.com");
		System.out.println(driver.getTitle());
		extent.flush();
	}
	
	
	
	
}
