package tests;

import core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;

public class HandphoneTabletTest extends BaseTest {
    private HomePage homePage;

    @BeforeMethod
    public void initPage() {
        // driver dari BaseTest (sudah di-set di BeforeMethod BaseTest)
        homePage = new HomePage(driver);
        homePage.open();
        homePage.closePopup();
    }

    @Test
    public void testClickHandphoneTablet() {
        homePage.clickHandphoneTablet();

        // verifikasi URL berubah ke kategori Handphone & Tablet
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
                currentUrl.contains("/p/handphone-tablet"),
                "Gagal menuju halaman Handphone & Tablet! URL: " + currentUrl
        );
    }
}
