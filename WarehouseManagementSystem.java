import java.util.*;
class Product {
    int id;
    String name;
    int quantity;
    double price;

    Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    void display() {
        System.out.println("ID: " + id + 
                           " | Name: " + name + 
                           " | Quantity: " + quantity + 
                           " | Price: " + price);
    }
}
public class WarehouseManagementSystem {

    static ArrayList<Product> inventory = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        inventory.add(new Product(id, name, qty, price));
        System.out.println("✅ Product Added Successfully!\n");
    }
    public static void viewProducts() {
        if (inventory.isEmpty()) {
            System.out.println("⚠ No products in warehouse.\n");
            return;
        }

        System.out.println("\n--- Inventory List ---");
        for (Product p : inventory) {
            p.display();
        }
        System.out.println();
    }
    public static void searchProduct() {
        System.out.print("Enter Product ID to search: ");
        int id = sc.nextInt();

        for (Product p : inventory) {
            if (p.id == id) {
                System.out.println("✅ Product Found:");
                p.display();
                return;
            }
        }
        System.out.println("❌ Product Not Found.\n");
    }
    public static void updateProduct() {
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();

        for (Product p : inventory) {
            if (p.id == id) {
                System.out.print("Enter New Quantity: ");
                p.quantity = sc.nextInt();

                System.out.print("Enter New Price: ");
                p.price = sc.nextDouble();

                System.out.println("✅ Product Updated Successfully!\n");
                return;
            }
        }
        System.out.println("❌ Product Not Found.\n");
    }
    public static void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();

        Iterator<Product> iterator = inventory.iterator();

        while (iterator.hasNext()) {
            Product p = iterator.next();
            if (p.id == id) {
                iterator.remove();
                System.out.println("✅ Product Deleted Successfully!\n");
                return;
            }
        }
        System.out.println("❌ Product Not Found.\n");
    }
    public static void menu() {
        while (true) {
            System.out.println("========== WAREHOUSE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    viewProducts();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    updateProduct();
                    break;
                case 5:
                    deleteProduct();
                    break;
                case 6:
                    System.out.println("Exiting System... Thank You!");
                    return;
                default:
                    System.out.println("⚠ Invalid Choice!\n");
            }
        }
    }
    public static void main(String[] args) {
        menu();
    }
}