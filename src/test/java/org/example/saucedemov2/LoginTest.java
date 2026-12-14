package org.example.saucedemov2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

class LoginTest
{
    private static final boolean HEADLESS = false; // false = visible browser window

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    void setUp()
    {
        ChromeOptions options = new ChromeOptions();
        if (HEADLESS) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @AfterEach
    void tearDown()
    {
        driver.quit();
    }

    @Test
    void validLogin()
    {
        loginPage.login("standard_user", "secret_sauce");
        assertEquals("Products", loginPage.getTitle());
    }

    @Test
    void lockedOutUser()
    {
        loginPage.login("locked_out_user", "secret_sauce");
        assertTrue(loginPage.getErrorText().contains("locked out"));
    }
}
