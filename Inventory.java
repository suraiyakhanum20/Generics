package generic;

import java.util.ArrayList;
import java.util.List;

public class Inventory<T> {
	private List<T> products;

    public Inventory() {
        products = new ArrayList<>();
    }

    // Generic method to add a product
    public void addProduct(T product) {
        products.add(product);
        System.out.println("Added: " + product);
    }

    // Generic method to remove a product
    public void removeProduct(T product) {
        if (products.remove(product)) {
            System.out.println("Removed: " + product);
        } else {
            System.out.println("Product not found in inventory.");
        }
    }

    // Display all products
    public void displayInventory() {
        System.out.println("\nCurrent Inventory:");
        for (T product : products) {
            System.out.println(product);
        }
    }
}


