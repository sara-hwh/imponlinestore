import model.Product;
import model.User;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        User user = new User();
        user.setId(1);
        user.setFirstName("Ana");
        user.setLastName("Flower");
        user.setEmail("ana_flower1@gmail.com");
        user.setPassword("flower123");

        user.displayInfo();

        Product product = new Product();
        product.setId(1);
        product.setName("Laptop Asus");
        product.setPrice(670.67);
        product.setQuantity(30);

        product.displayInfo();

    }
}