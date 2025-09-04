package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators using @FindBy annotations
    @FindBy(xpath = "//input[@type='text' or @type='email' or contains(@placeholder, 'User') or contains(@placeholder, 'user') or contains(@placeholder, 'ID') or contains(@placeholder, 'id')]")
    private WebElement userIdField;

    @FindBy(xpath = "//input[@type='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[contains(text(), 'Login') or contains(@class, 'login') or @type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//span[contains(@class, 'eye') or contains(@class, 'visibility')] | //i[contains(@class, 'eye') or contains(@class, 'visibility')] | //*[contains(@class, 'toggle-password')] | //*[@role='button' and contains(@aria-label, 'password')]")
    private WebElement passwordVisibilityToggle;

    @FindBy(xpath = "//*[contains(@class, 'error') or contains(@class, 'alert') or contains(@class, 'message')] | //div[contains(text(), 'Invalid') or contains(text(), 'Error') or contains(text(), 'incorrect')]")
    private WebElement errorMessage;

    @FindBy(tagName = "title")
    private WebElement pageTitle;

    // Alternative locators (fallback strategies)
    private final By userIdFieldAlt = By.cssSelector("input[placeholder*='user'], input[placeholder*='User'], input[placeholder*='ID'], input[placeholder*='email']");
    private final By passwordFieldAlt = By.cssSelector("input[type='password']");
    private final By loginButtonAlt = By.cssSelector("button[type='submit'], .login-btn, .btn-login");
    private final By errorMessageAlt = By.cssSelector(".error, .alert, .message, .error-message, .alert-danger");

    // Constructor
    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    // Helper method to find elements with fallback strategy
    private WebElement findElementWithFallback(WebElement primary, By fallback) {
        try {
            if (primary != null && primary.isDisplayed()) {
                return primary;
            }
        } catch (Exception e) {
            // Primary element not found, try fallback
        }
        
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(fallback));
        } catch (Exception e) {
            System.out.println("Element not found with fallback strategy: " + fallback);
            return null;
        }
    }

    // Page Actions
    public void enterUserId(String userId) {
        WebElement element = findElementWithFallback(userIdField, userIdFieldAlt);
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.clear();
            element.sendKeys(userId);
            System.out.println("Entered User ID: " + userId);
        } else {
            System.out.println("User ID field not found");
        }
    }

    public void enterPassword(String password) {
        WebElement element = findElementWithFallback(passwordField, passwordFieldAlt);
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.clear();
            element.sendKeys(password);
            System.out.println("Entered password");
        } else {
            System.out.println("Password field not found");
        }
    }

    public void clickLoginButton() {
        WebElement element = findElementWithFallback(loginButton, loginButtonAlt);
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            System.out.println("Clicked login button");
        } else {
            System.out.println("Login button not found");
        }
    }

    public void clickPasswordVisibilityToggle() {
        try {
            if (passwordVisibilityToggle != null && passwordVisibilityToggle.isDisplayed()) {
                wait.until(ExpectedConditions.elementToBeClickable(passwordVisibilityToggle));
                passwordVisibilityToggle.click();
                System.out.println("Clicked password visibility toggle");
            } else {
                System.out.println("Password visibility toggle not found or not visible");
            }
        } catch (Exception e) {
            System.out.println("Could not interact with password visibility toggle: " + e.getMessage());
        }
    }

    // Verification Methods
    public boolean isLoginButtonEnabled() {
        try {
            WebElement element = findElementWithFallback(loginButton, loginButtonAlt);
            if (element != null) {
                boolean enabled = element.isEnabled();
                System.out.println("Login button enabled status: " + enabled);
                return enabled;
            }
        } catch (Exception e) {
            System.out.println("Error checking login button status: " + e.getMessage());
        }
        return false;
    }

    public boolean isPasswordMasked() {
        try {
            WebElement element = findElementWithFallback(passwordField, passwordFieldAlt);
            if (element != null) {
                String type = element.getAttribute("type");
                boolean masked = "password".equals(type);
                System.out.println("Password field type: " + type + ", Masked: " + masked);
                return masked;
            }
        } catch (Exception e) {
            System.out.println("Error checking password masking: " + e.getMessage());
        }
        return false;
    }

    public String getErrorMessage() {
        try {
            WebElement element = findElementWithFallback(errorMessage, errorMessageAlt);
            if (element != null && element.isDisplayed()) {
                String message = element.getText();
                System.out.println("Error message found: " + message);
                return message;
            }
        } catch (Exception e) {
            System.out.println("No error message found or not visible");
        }
        return "";
    }

    public boolean isErrorMessageDisplayed() {
        try {
            WebElement element = findElementWithFallback(errorMessage, errorMessageAlt);
            if (element != null) {
                boolean displayed = element.isDisplayed();
                System.out.println("Error message displayed: " + displayed);
                return displayed;
            }
        } catch (Exception e) {
            System.out.println("Error message element not found");
        }
        return false;
    }

    public boolean isUserIdFieldPresent() {
        try {
            WebElement element = findElementWithFallback(userIdField, userIdFieldAlt);
            boolean present = element != null && element.isDisplayed();
            System.out.println("User ID field present: " + present);
            return present;
        } catch (Exception e) {
            System.out.println("User ID field not found: " + e.getMessage());
            return false;
        }
    }

    public boolean isPasswordFieldPresent() {
        try {
            WebElement element = findElementWithFallback(passwordField, passwordFieldAlt);
            boolean present = element != null && element.isDisplayed();
            System.out.println("Password field present: " + present);
            return present;
        } catch (Exception e) {
            System.out.println("Password field not found: " + e.getMessage());
            return false;
        }
    }

    public boolean isLoginButtonPresent() {
        try {
            WebElement element = findElementWithFallback(loginButton, loginButtonAlt);
            boolean present = element != null && element.isDisplayed();
            System.out.println("Login button present: " + present);
            return present;
        } catch (Exception e) {
            System.out.println("Login button not found: " + e.getMessage());
            return false;
        }
    }

    public boolean isPasswordVisibilityTogglePresent() {
        try {
            boolean present = passwordVisibilityToggle != null && passwordVisibilityToggle.isDisplayed();
            System.out.println("Password visibility toggle present: " + present);
            return present;
        } catch (Exception e) {
            System.out.println("Password visibility toggle not found: " + e.getMessage());
            return false;
        }
    }

    public String getPageTitle() {
        try {
            String title = driver.getTitle();
            System.out.println("Page title: " + title);
            return title;
        } catch (Exception e) {
            System.out.println("Could not get page title: " + e.getMessage());
            return "";
        }
    }

    public void clearFields() {
        try {
            WebElement userElement = findElementWithFallback(userIdField, userIdFieldAlt);
            WebElement passElement = findElementWithFallback(passwordField, passwordFieldAlt);
            
            if (userElement != null) {
                userElement.clear();
            }
            if (passElement != null) {
                passElement.clear();
            }
            System.out.println("Cleared all input fields");
        } catch (Exception e) {
            System.out.println("Error clearing fields: " + e.getMessage());
        }
    }

    // Composite Actions
    public void performLogin(String userId, String password) {
        enterUserId(userId);
        enterPassword(password);
        clickLoginButton();
    }

    public void waitForPageLoad() {
        try {
            Thread.sleep(2000); // Basic wait for page elements to load
            wait.until(ExpectedConditions.presenceOfElementLocated(passwordFieldAlt));
        } catch (Exception e) {
            System.out.println("Page load wait completed with exception: " + e.getMessage());
        }
    }
}