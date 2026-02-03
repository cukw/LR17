package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.UploadDownloadPage;

import java.io.File;
import java.nio.file.Paths;

public class UploadDownloadTest extends BaseTest {

    @Test
    public void testFileUpload() {
        UploadDownloadPage uploadDownloadPage = new UploadDownloadPage(driver, wait);
        uploadDownloadPage.open();

        String tempDir = System.getProperty("java.io.tmpdir");
        String filePath = Paths.get(tempDir, "test_upload.txt").toString();

        try {

            File file = new File(filePath);
            if (file.createNewFile()) {
                System.out.println("Файл создан: " + filePath);
            }

            uploadDownloadPage.uploadFile(filePath);

            String uploadedPath = uploadDownloadPage.getUploadedFilePath();
            Assert.assertTrue(uploadedPath.contains("test_upload.txt"),
                    "Ожидалось отображение имени загруженного файла");

        } catch (Exception e) {
            Assert.fail("Ошибка при создании файла: " + e.getMessage());
        } finally {
            new File(filePath).delete();
        }
    }
}