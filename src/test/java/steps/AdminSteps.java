package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AdminSteps {

    private WebDriver driver;
    private WebDriverWait wait;
    private final String BASE_URL = "https://automationintesting.online/admin";

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // --- Scenario 01: Login ---

    @Given("the user is on the admin login page")
    public void theUserIsOnTheAdminLoginPage() {
        driver.get(BASE_URL);
        List<WebElement> hackButtons = driver.findElements(By.xpath("//button[contains(text(),'Let me hack')]"));
        if (!hackButtons.isEmpty() && hackButtons.get(0).isDisplayed()) {
            hackButtons.get(0).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWithUsernameAndPassword(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("doLogin")).click();
    }

    @Then("the user should be redirected to the {string} page")
    public void theUserShouldBeRedirectedToThePage(String expectedPath) {
        wait.until(ExpectedConditions.urlContains(expectedPath));
        Assertions.assertTrue(driver.getCurrentUrl().contains(expectedPath));
    }

    @And("the {string} button should be displayed")
    public void theButtonShouldBeDisplayed(String buttonText) {
        WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[text()='" + buttonText + "'] | //button[text()='" + buttonText + "']")
        ));
        Assertions.assertTrue(button.isDisplayed());
    }

    @And("the room creation form should be visible")
    public void theRoomCreationFormShouldBeVisible() {
        WebElement roomForm = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("roomName")));
        Assertions.assertTrue(roomForm.isDisplayed());
    }

    // --- Scenario 02: Create Room ---

    @Given("the user is logged into the admin panel as {string}")
    public void theUserIsLoggedIntoTheAdminPanelAs(String username) {
        theUserIsOnTheAdminLoginPage();
        theUserLogsInWithUsernameAndPassword(username, "password");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("roomName")));
    }

    @When("the user enters room number {string}")
    public void theUserEntersRoomNumber(String roomNumber) {
        driver.findElement(By.id("roomName")).sendKeys(roomNumber);
    }

    @And("selects room type {string} and accessible option {string}")
    public void selectsRoomTypeAndAccessibleOption(String type, String accessible) {
        Select typeDropdown = new Select(driver.findElement(By.id("type")));
        typeDropdown.selectByVisibleText(type);

        Select accessibleDropdown = new Select(driver.findElement(By.id("accessible")));
        accessibleDropdown.selectByVisibleText(accessible);
    }

    @And("enters room price {string}")
    public void entersRoomPrice(String price) {
        driver.findElement(By.id("roomPrice")).sendKeys(price);
    }

    @When("the user clicks the {string} button")
    @And("clicks the {string} button")
    public void clicksTheButton(String buttonText) {
        driver.findElement(By.xpath("//button[text()='" + buttonText + "'] | //a[text()='" + buttonText + "']")).click();
    }

    @Then("the new room {string} with type {string} and price {string} should be displayed in the rooms list")
    public void theNewRoomShouldBeDisplayedInTheRoomsList(String roomNumber, String type, String price) {
        WebElement createdRoom = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@data-testid='roomlisting']//p[text()='" + roomNumber + "']")
        ));
        Assertions.assertTrue(createdRoom.isDisplayed());
    }

    // --- Scenario 03: Logout ---

    @Then("the user should be redirected to the main page")
    public void theUserShouldBeRedirectedToTheMainPage() {
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/admin")));
        Assertions.assertFalse(driver.getCurrentUrl().contains("/admin"));
    }

    @And("the {string} link should be displayed in the navigation bar")
    public void theLinkShouldBeDisplayedInTheNavigationBar(String linkText) {
        WebElement navLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[text()='" + linkText + "']")
        ));
        Assertions.assertTrue(navLink.isDisplayed());
    }
}
