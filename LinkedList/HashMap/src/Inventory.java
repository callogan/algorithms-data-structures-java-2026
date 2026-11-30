import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private HashMap<String, Product> products;

    public Inventory() {
        this.products = new HashMap<>();
    }

    public void addProduct(Product product) {
        products.put(product.getProductCode(), product);
    }

    public boolean removeProduct(String productCode) {
        return products.remove(productCode) != null;
    }

    public Product findProduct(String productCode) {
        return products.get(productCode);
    }

    public void printAllProducts() {
        if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        for (Map.Entry<String, Product> entry : products.entrySet()) {
            System.out.println(entry.getValue());
        }
    }
}