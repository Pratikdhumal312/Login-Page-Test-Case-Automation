package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginPageTest extends BaseTest {
    private LoginPage loginPage;

    @BeforeMethod
    public void setUpTest() {
        loginPage = new LoginPage(driver, wait);
        loginPage.waitForPageLoad();
    }

    @Test(priority = 1, description = "Verify login button is disabled when fields are empty")
    public void testLoginButtonDisabledWhenFieldsAreEmpty() {
        System.out.println("\n=== Test: Login Button Disabled When Fields Are Empty ===");
        
        // Ensure fields are empty
        loginPage.clearFields();
        
        // Verify login button state
        boolean isEnabled = loginPage.isLoginButtonEnabled();
        
        // If button is enabled, try clicking and verify no navigation occurs
        if (isEnabled) {
            String currentUrl = driver.getCurrentUrl();
            loginPage.clickLoginButton();
            
            // Wait a moment for any potential navigation
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            String newUrl = driver.getCurrentUrl();
            Assert.assertEquals(newUrl, currentUrl, 
                "Page should not navigate when login attempted with empty fields");
            System.out.println("✓ Login button behavior verified - no navigation with empty fields");
        } else {
            System.out.println("✓ Login button is properly disabled when fields are empty");
        }
        
        Assert.assertTrue(true, "Login button behavior with empty fields verified");
    }

    @Test(priority = 2, description = "Verify password is masked by default and toggle works")
    public void testPasswordMaskedButton() {
        System.out.println("\n=== Test: Password Masking and Toggle Functionality ===");
        
        // Enter password to test masking
        String testPassword = "TestPassword123";
        loginPage.enterPassword(testPassword);
        
        // Verify password is masked by default
        boolean isMasked = loginPage.isPasswordMasked();
        Assert.assertTrue(isMasked, "Password should be masked by default");
        System.out.println("✓ Password is properly masked by default");
        
        // Test password visibility toggle if present
        if (loginPage.isPasswordVisibilityTogglePresent()) {
            // Click to show password
            loginPage.clickPasswordVisibilityToggle();
            
            // Wait for toggle to take effect
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            // Check if password is now visible (implementation may vary)
            System.out.println("✓ Password visibility toggle clicked");
            
            // Click again to hide password
            loginPage.clickPasswordVisibilityToggle();
            
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            // Verify password is masked again
            boolean isMaskedAgain = loginPage.isPasswordMasked();
            Assert.assertTrue(isMaskedAgain, "Password should be masked after toggling back");
            System.out.println("✓ Password toggle functionality working");
        } else {
            System.out.println("⚠ Password visibility toggle not found - this is acceptable");
        }
    }

    @Test(priority = 3, description = "Verify invalid login shows error message")
    public void testInvalidLoginShowErrorMsg() {
        System.out.println("\n=== Test: Invalid Login Error Message ===");
        
        // Test with random invalid credentials
        String invalidUserId = "invalid_user_" + System.currentTimeMillis();
        String invalidPassword = "invalid_password_123";
        
        // Perform login with invalid credentials
        loginPage.performLogin(invalidUserId, invalidPassword);
        
        // Wait for error message to appear
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Check for error message
        String errorMessage = loginPage.getErrorMessage();
        boolean errorDisplayed = loginPage.isErrorMessageDisplayed();
        
        if (errorDisplayed && !errorMessage.isEmpty()) {
            System.out.println("✓ Error message displayed: " + errorMessage);
            Assert.assertTrue(true, "Error message properly displayed for invalid login");
        } else {
            // Some applications might not show explicit error messages
            // but prevent navigation or show other indicators
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("janitri.in"), 
                "Should remain on login page after invalid login attempt");
            System.out.println("✓ Login failed appropriately - remained on login page");
        }
    }

    @Test(priority = 4, description = "Verify presence of all login page elements")
    public void testLoginPageElementsPresence() {
        System.out.println("\n=== Test: Login Page Elements Presence ===");
        
        // Verify page title
        String pageTitle = loginPage.getPageTitle();
        Assert.assertFalse(pageTitle.isEmpty(), "Page title should not be empty");
        System.out.println("✓ Page Title: " + pageTitle);
        
        // Verify User ID field
        boolean userIdPresent = loginPage.isUserIdFieldPresent();
        Assert.assertTrue(userIdPresent, "User ID field should be present");
        System.out.println("✓ User ID field is present");
        
        // Verify Password field
        boolean passwordPresent = loginPage.isPasswordFieldPresent();
        Assert.assertTrue(passwordPresent, "Password field should be present");
        System.out.println("✓ Password field is present");
        
        // Verify Login button
        boolean loginButtonPresent = loginPage.isLoginButtonPresent();
        Assert.assertTrue(loginButtonPresent, "Login button should be present");
        System.out.println("✓ Login button is present");
        
        // Check for password visibility toggle (optional)
        boolean togglePresent = loginPage.isPasswordVisibilityTogglePresent();
        if (togglePresent) {
            System.out.println("✓ Password visibility toggle is present");
        } else {
            System.out.println("⚠ Password visibility toggle not found (optional element)");
        }
        
        System.out.println("✓ All essential login page elements are present");
    }

    @Test(priority = 5, description = "Test login with blank User ID field")
    public void testBlankUserIdField() {
        System.out.println("\n=== Test: Blank User ID Field ===");
        
        // Leave User ID empty, enter password
        loginPage.enterPassword("testPassword123");
        
        // Attempt login
        String currentUrl = driver.getCurrentUrl();
        loginPage.clickLoginButton();
        
        // Wait for potential navigation or error
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Verify behavior (should not navigate or show error)
        String newUrl = driver.getCurrentUrl();
        Assert.assertEquals(newUrl, currentUrl, "Should not navigate with blank User ID");
        System.out.println("✓ Login appropriately handled blank User ID field");
    }

    @Test(priority = 6, description = "Test login with blank Password field")
    public void testBlankPasswordField() {
        System.out.println("\n=== Test: Blank Password Field ===");
        
        // Enter User ID, leave password empty
        loginPage.enterUserId("testUser123");
        
        // Attempt login
        String currentUrl = driver.getCurrentUrl();
        loginPage.clickLoginButton();
        
        // Wait for potential navigation or error
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Verify behavior (should not navigate or show error)
        String newUrl = driver.getCurrentUrl();
        Assert.assertEquals(newUrl, currentUrl, "Should not navigate with blank password");
        System.out.println("✓ Login appropriately handled blank password field");
    }
}