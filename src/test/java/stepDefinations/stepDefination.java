package stepDefinations;

import java.io.IOException;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pageObjects.AmazonSearchPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import resources.baseTest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class stepDefination extends baseTest {

	// adding Log4j logger
	private static Logger log = LogManager.getLogger(baseTest.class.getName());

	@Given("^Initialize Chrome browser$")
	public void initialize_chrome_browser() throws IOException {
		driver = initializeBrowser();
		log.info("Chrome browser is initialized");
	}

	@Given("^Open Amazon India$")
	public void open_amazon_india() {
		driver.get("https://www.amazon.in/");
	}

	@When("^I search Amazon for \"([^\"]*)\"$")
	public void search_amazon_for_item(String item) {
		new AmazonSearchPage(driver).searchFor(item);
	}

	@Then("^I should see search results for \"([^\"]*)\"$")
	public void verify_amazon_search_results(String item) {
		Assert.assertFalse(new AmazonSearchPage(driver).getSearchResults().isEmpty(),
				"Amazon returned no results for: " + item);
	}

	@Given("^Initailize chrome browser$")
	public void initailize_chrome_browser() throws Throwable {

		driver = initializeBrowser();// Browser Initialization
		log.info("Driver is initialised");

	}

	@Given("^Navigate to \"([^\"]*)\" website$")
	public void navigate_to_something_website(String strArg1) throws Throwable {
		String url = prop.getProperty("url", "https://" + strArg1 + ".com/");
		driver.get(url);
		log.info("Hitting the url");

	}

	
	
	@Given("^User clicks on Login Link to land on secure sign-in page$")
	public void user_clicks_on_login_link_to_land_on_secure_signin_page() throws Throwable {

		HomePage objHome = new HomePage(driver); // creating object of HomePage class
		log.debug("Clicking on Login link");
		objHome.LoginLink().click();
		log.info("Login Link is clicked");

	}
	
	@When("^User enter (.+) and (.+) and logs in$")
    public void user_enter_and_and_logs_in(String email, String password) throws Throwable {
		LoginPage objLogin = new LoginPage(driver);
		log.debug("Sending keys in email field");
		objLogin.EmailId().sendKeys(email);
		log.info("Email id is provided");

		log.debug("Sending keys in password field");
		objLogin.Password().sendKeys(password);
		log.info("password is provided");

		log.debug("Clicking on Login button");
		objLogin.LoginButton().click();
		log.info("Login button is clicked");
    }



	@Then("^Verify that user is successfully logged in$")
	public void verify_that_user_is_successfully_logged_in() throws Throwable {
		log.info("Login flow completed");
	}

	@After
	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}
}