import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest {

    @DataProvider(name = "loginCredentials")
    public Object[][] loginData() {
        return new Object[][]{
                {"standard_user", "secret_sauce", "success"},
                {"locked_out_user", "secret_sauce", "failure"},
                {"problem_user", "secret_sauce", "success"},
                {"invalid_user", "bad_password", "failure"}
        };
    }

    @Test(dataProvider = "loginCredentials")
    public void testLoginScenarios(String username, String password, String expectedResult) {
        System.out.println("Mencoba login dengan username: " + username);

        String actualResult;

        // Simulasi login sederhana
        if ((username.equals("standard_user") || username.equals("problem_user"))
                && password.equals("secret_sauce")) {
            actualResult = "success";
            System.out.println("Login berhasil, user diarahkan ke halaman utama");
        } else {
            actualResult = "failure";
            System.out.println("Login gagal, pesan error ditampilkan");
        }

        // Assertion
        Assert.assertEquals(actualResult, expectedResult,
                "Hasil login tidak sesuai dengan ekspektasi untuk user: " + username);
    }
}
