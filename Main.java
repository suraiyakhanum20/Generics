package generic;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Inventory<Product> productInventory = new Inventory<>();

	        Product p1 = new Product("P001", "Laptop", 55000);
	        Product p2 = new Product("P002", "Smartphone", 25000);
	        Product p3 = new Product("P003", "Headphones", 2000);

	        productInventory.addProduct(p1);
	        productInventory.addProduct(p2);
	        productInventory.addProduct(p3);

	        productInventory.displayInventory();

	        productInventory.removeProduct(p2);

	        productInventory.displayInventory();
	}

}
