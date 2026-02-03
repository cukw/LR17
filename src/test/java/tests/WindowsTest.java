package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.WindowsPage;

public class WindowsTest extends BaseTest {

    @Test
    public void testNewTab() {
        WindowsPage windowsPage = new WindowsPage(driver, wait);
        windowsPage.open();

        String originalWindow = windowsPage.getCurrentWindowHandle();

        windowsPage.openNewTab();
        try {
            Thread.sleep(1000); // Даем время на открытие
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        windowsPage.switchToNewTab();

        String headingText = windowsPage.getSampleHeadingText();
        Assert.assertEquals(headingText, "This is a sample page",
                "Ожидался другой текст в новой вкладке");

        windowsPage.closeCurrentTabAndSwitchBack(originalWindow);

        Assert.assertTrue(driver.getCurrentUrl().contains("browser-windows"),
                "Ожидалось возвращение на страницу browser-windows");
    }
}