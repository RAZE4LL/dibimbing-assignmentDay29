import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HomePageValidationTest {

    // Hard Assert → langsung berhenti kalau gagal
    @Test
    public void verifyHomePageTitle() {
        String actualTitle = "E-Commerce - Home";
        String expectedTitle = "My Shop - Home"; // sengaja salah

        System.out.println("Memverifikasi title halaman utama...");
        Assert.assertEquals(actualTitle, expectedTitle, "Judul halaman tidak sesuai");

        System.out.println("Baris ini tidak akan dijalankan jika assert gagal");
    }

    // Soft Assert → jalankan semua, laporkan di akhir
    @Test
    public void verifyHomePageElements() {
        SoftAssert softAssert = new SoftAssert();

        boolean logoVisible = true;
        String buttonText = "Buy Now";
        boolean footerLinkAvailable = false; // sengaja salah

        System.out.println("Memverifikasi elemen-elemen di halaman utama...");
        softAssert.assertTrue(logoVisible, "Logo seharusnya terlihat");
        softAssert.assertEquals(buttonText, "Purchase", "Teks tombol tidak sesuai");
        softAssert.assertTrue(footerLinkAvailable, "Link footer seharusnya ada");

        System.out.println("Semua pengecekan sudah dijalankan, menampilkan hasil...");
        softAssert.assertAll();
    }
}
