import org.testng.annotations.Test;

public class ProductFeatureTest {

    @Test(groups = {"smoke"})
    public void addProductToCart() {
        System.out.println("Cek apakah user bisa menambahkan produk ke keranjang");
    }

    @Test(groups = {"regression"})
    public void removeProductFromCart() {
        System.out.println("Cek apakah user bisa menghapus produk dari keranjang");
    }

    @Test(groups = {"smoke", "regression"})
    public void checkoutProcess() {
        System.out.println("Cek apakah user bisa melakukan checkout sampai pembayaran");
    }
}
