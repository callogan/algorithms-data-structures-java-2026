public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();

        Product p1 = new Product("A101", "Laptop", 15);
        Product p2 = new Product("B202", "Mouse", 50);
        Product p3 = new Product("C303", "Keyboard", 30);

        inventory.addProduct(p1);
        inventory.addProduct(p2);
        inventory.addProduct(p3);

        System.out.println("All products:");
        inventory.printAllProducts();

        System.out.println("\nSearching for product B202:");
        System.out.println(inventory.findProduct("B202"));

        System.out.println("\nRemoving product A101:");
        inventory.removeProduct("A101");

        System.out.println("\nAll products after removal:");
        inventory.printAllProducts();
    }
}