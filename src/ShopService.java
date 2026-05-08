import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ShopService {
    private List<Product> products = new ArrayList<>();
    private final String FILE_NAME = "products.dat";

    public void addProduct(String name, double price, int quantity) {
        products.add(new Product(name, price, quantity));
    }

    public void showProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
        } else {
            products.forEach(System.out::println);
        }
    }

    public Product findProduct(String name) {
        return products.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public void deleteProduct(String name) {
        products.removeIf(p -> p.getName().equalsIgnoreCase(name));
    }

    public void save() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(products);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void load() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            products = (List<Product>) ois.readObject();
        } catch (Exception e) {
            System.out.println("No saved data found.");
        }
    }
}