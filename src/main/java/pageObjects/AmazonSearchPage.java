package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonSearchPage {
	private final WebDriver driver;
	private final WebDriverWait wait;
	private final By searchBox = By.id("twotabsearchtextbox");
	private final By searchButton = By.id("nav-search-submit-button");
	private final By searchResults = By.cssSelector("div[data-component-type='s-search-result']");

	public AmazonSearchPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	public void searchFor(String item) {
		WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
		searchInput.clear();
		searchInput.sendKeys(item);
		wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
	}

	public List<WebElement> getSearchResults() {
		return wait.until(currentDriver -> {
			List<WebElement> results = currentDriver.findElements(searchResults);
			return results.isEmpty() ? null : results;
		});
	}
}
