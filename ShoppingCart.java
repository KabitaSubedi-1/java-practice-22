import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Product {
    private final String name;
    private final double price;
    private int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    String getName() {
        return name;
    }

    double getPrice() {
        return price;
    }

    int getQuantity() {
        return quantity;
    }

    void addQuantity(int amount) {
        quantity += amount;
    }

    double getTotalPrice() {
        return price * quantity;
    }
}

public class ShoppingCart {
    private final List<Product> cartItems = new ArrayList<>();

    public void addToCart(String name, double price, int quantity) {
        for (Product product : cartItems) {
            if (product.getName().equalsIgnoreCase(name)) {
                product.addQuantity(quantity);
                return;
            }
        }

        cartItems.add(new Product(name, price, quantity));
    }

    public void removeFromCart(String name) {
        Iterator<Product> iterator = cartItems.iterator();

        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                return;
            }
        }
    }

    public double calculateTotal() {
        double total = 0;

        for (Product product : cartItems) {
            total += product.getTotalPrice();
        }

        return total;
    }

    public void displayCart() {
        System.out.println("Shopping Cart");
        System.out.println("-----------------------------");

        if (cartItems.isEmpty()) {
            System.out.println("Your cart is empty.");
        } else {
            for (Product product : cartItems) {
                System.out.println(
                    product.getName()
                        + " - $"
                        + product.getPrice()
                        + " x "
                        + product.getQuantity()
                        + " = $"
                        + product.getTotalPrice()
                );
            }
        }

        System.out.println("-----------------------------");
        System.out.println("Total Amount: $" + calculateTotal());
    }

    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.addToCart("Laptop", 800.0, 1);
        cart.addToCart("Mouse", 25.0, 2);
        cart.addToCart("Keyboard", 45.0, 1);
        cart.addToCart("Mouse", 25.0, 1);

        cart.displayCart();

        System.out.println();
        System.out.println("Removing Keyboard from cart...");
        cart.removeFromCart("Keyboard");
        System.out.println();

        cart.displayCart();
    }
}
