import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Order implements Serializable {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product, int amount) {
        if (product.getQuantity() >= amount) {
            products.add(new Product(product.getName(), product.getPrice(), amount));
            product.setQuantity(product.getQuantity() - amount);
        } else {
            System.out.println("Not enough stock!");
        }
    }

    public double getTotal() {
        return products.stream()
                .mapToDouble(p -> p.getPrice() * p.getQuantity())
                .sum();
    }

    public void printOrder() {
        products.forEach(System.out::println);
        System.out.println("Total: " + getTotal());
    }
}