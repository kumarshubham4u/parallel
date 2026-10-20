package resources;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class baseTest {
	public WebDriver driver;
	public Properties prop;

	public WebDriver initializeBrowser() throws IOException {
		prop = new Properties();
		try (InputStream input = getClass().getClassLoader().getResourceAsStream("data.properties")) {
			if (input == null) {
				throw new FileNotFoundException("data.properties was not found on the classpath");
			}
			prop.load(input);
		}

		String browserName = prop.getProperty("browser", "chrome").toLowerCase();
		if (browserName.contains("chrome")) {
			ChromeOptions options = new ChromeOptions();
			if (browserName.contains("headless")) {
				options.addArguments("--headless");
			}
			driver = new ChromeDriver(options);
		} else if (browserName.contains("firefox")) {
			FirefoxOptions options = new FirefoxOptions();
			if (browserName.contains("headless")) {
				options.addArguments("--headless");
			}
			driver = new FirefoxDriver(options);
		} else if (browserName.equals("ie")) {
			Path driverPath = Path.of("drivers", "internetExplorerDriver", "IEDriverServer3_4.exe")
					.toAbsolutePath();
			if (Files.isExecutable(driverPath)) {
				System.setProperty("webdriver.ie.driver", driverPath.toString());
			}
			driver = new InternetExplorerDriver();
		} else {
			throw new IllegalArgumentException("Unsupported browser configured: " + browserName);
		}

		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}

	public String getScreenshotPath(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot screenshotDriver = (TakesScreenshot) driver;
		File source = screenshotDriver.getScreenshotAs(OutputType.FILE);
		Path reports = Path.of("reports");
		Files.createDirectories(reports);
		Path destination = reports.resolve(testCaseName + ".png").toAbsolutePath();
		FileUtils.copyFile(source, destination.toFile());
		return destination.toString();
	}
}
