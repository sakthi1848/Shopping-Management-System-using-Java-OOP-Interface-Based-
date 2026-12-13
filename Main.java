import java.util.ArrayList;
import java.util.List;

interface ShoppingOperations {
    void addProduct(Product p);
    void addCustomer(Customer c);
    void placeOrder(Order o);
    void showProducts();
    void showCustomers();
    void showOrders();
}

class Product {
    private final int id;
    private final String name;
    private final double price;

    Product(int id, String name, double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Product price cannot be negative.");
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double getPrice() {
        return price;
    }

    void display() {
        System.out.println(id + " " + name + " Rs." + price);
    }
}

class Customer {
    private final int id;
    private final String name;
    private final String mobile;

    Customer(int id, String name, String mobile) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
    }

    void display() {
        System.out.println(id + " " + name + " " + mobile);
    }
}

class Order {
    private final Product product;
    private final int quantity;

    Order(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Order quantity must be positive.");
        }
        this.product = product;
        this.quantity = quantity;
    }

    double getTotal() {
        return product.getPrice() * quantity;
    }

    void display() {
        product.display();
        System.out.println("Qty: " + quantity + " Total: Rs." + getTotal());
    }
}

class ShoppingSystem implements ShoppingOperations {
    private final List<Product> products = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();

    @Override
    public void addProduct(Product p) {
        if (p != null) {
            products.add(p);
        }
    }

    @Override
    public void addCustomer(Customer c) {
        if (c != null) {
            customers.add(c);
        }
    }

    @Override
    public void placeOrder(Order o) {
        if (o != null) {
            orders.add(o);
        }
    }

    @Override
    public void showProducts() {
        for (Product p : products) {
            p.display();
        }
    }

    @Override
    public void showCustomers() {
        for (Customer c : customers) {
            c.display();
        }
    }

    @Override
    public void showOrders() {
        for (Order o : orders) {
            o.display();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        ShoppingSystem shop = new ShoppingSystem();
        Product p1 = new Product(1, "Laptop", 100000);
        Customer c1 = new Customer(101, "sakthi", "8015880158");
        Order o1 = new Order(p1, 2);

        shop.addProduct(p1);
        shop.addCustomer(c1);
        shop.placeOrder(o1);

        shop.showProducts();
        shop.showCustomers();
        shop.showOrders();
    }
}
