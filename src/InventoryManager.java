
import java.util.*;
import java.util.stream.Collectors;

/**
 * This program is a simple inventory management system.
 * It's designed to perform two main tasks:
 * 1. Calculate the total value of all products in the inventory.
 * 2. Find the product with the highest price.
 */
public class InventoryManager {
    private static double calculateTotalValue(List<Product> products) {
        double totalValue = 0.0;
//        for (int i = 0; i <= products.size()-1; i++) {
//            totalValue += products.get(i).getPrice();
//        }
        totalValue=products.stream().mapToDouble(Product::getPrice).sum();

        return totalValue;
    }

    private static String findMostExpensiveProduct(List<Product> products) {
        Product mostExpensive = null;
        for (Product product : products) {
            if (mostExpensive == null || product.getPrice() > mostExpensive.getPrice()) {
                mostExpensive = product;
            }
        }

        mostExpensive = products.stream().max(Comparator.comparing(Product::getPrice)).get();

        return mostExpensive.getName();
    }

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 1200.00));
        products.add(new Product("Mouse", 25.00));
        products.add(new Product("Keyboard", 75.00));
        products.add(new Product("Monitor", 300.00));

        Map<String, Object> smartphoneData = new HashMap<>();
        smartphoneData.put("name", "Smartphone");
        smartphoneData.put("price", "1350.00");

        Product smartphone = new Product((String)smartphoneData.get("name"), Double.valueOf(smartphoneData.get("price").toString()));
        products.add(smartphone);

        System.out.println("Total Inventory Value: " + calculateTotalValue(products));
        System.out.println("Most Expensive Product: " + findMostExpensiveProduct(products));
    }
}
