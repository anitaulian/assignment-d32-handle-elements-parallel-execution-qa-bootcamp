package tests;

import core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomePageTest extends BaseTest {
    private HomePage homePage;

    @BeforeMethod
    public void initPage() {
        // driver sudah diinisialisasi oleh BaseTest.setUp()
        homePage = new HomePage(driver);
        homePage.open();
        homePage.closePopup();
    }

    @Test
    public void testClickLogin() {
        homePage.clickLogin();
        Assert.assertTrue(homePage.isLoginPopupDisplayed(), "Login popup tidak muncul!");
    }
}
