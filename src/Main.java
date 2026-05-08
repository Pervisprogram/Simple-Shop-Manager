import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ShopService shop = new ShopService();
        shop.load();
        Scanner scanner = new Scanner(System.in);
        Order order = new Order();

        while (true) {
            System.out.println("\n1. Add product");
            System.out.println("2. Show products");
            System.out.println("3. Create order");
            System.out.println("4. Save");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Price: ");
                    double price = scanner.nextDouble();
                    System.out.print("Quantity: ");
                    int quantity = scanner.nextInt();
                    shop.addProduct(name, price, quantity);
                }
                case 2 -> shop.showProducts();
                case 3 -> {
                    shop.showProducts();
                    System.out.print("Enter product name: ");
                    String name = scanner.nextLine();
                    Product product = shop.findProduct(name);
                    if (product != null) {
                        System.out.print("Amount: ");
                        int amount = scanner.nextInt();
                        order.addProduct(product, amount);
                        order.printOrder();
                    } else {
                        System.out.println("Product not found.");
                    }
                }
                case 4 -> shop.save();
                case 5 -> {
                    shop.save();
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}