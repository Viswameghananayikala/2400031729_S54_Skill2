package com.klu.store;

import com.klu.store.dao.ProductDAO;
import com.klu.store.entity.Product;

public class App {
    public static void main(String[] args) {
        ProductDAO productDAO = new ProductDAO();

        // Insert some products
        Product product1 = new Product("Keyboard", "Mechanical Keyboard", 2500.0, 20);
        Product product2 = new Product("Monitor", "24 inch LED Monitor", 12000.0, 15);

        productDAO.addProduct(product1);
        productDAO.addProduct(product2);

        System.out.println("Products inserted successfully.");

        // Retrieve product by id (using product1's generated id)
        int searchId = product1.getPid();
        Product retrieved = productDAO.getProduct(searchId);
        if (retrieved != null) {
            System.out.println("Retrieved Product: " + retrieved.getName() + ", Price: " + retrieved.getPrice());
        } else {
            System.out.println("No product found with id: " + searchId);
        }

        // Update product price and quantity
        productDAO.updateProduct(searchId, 2200.0, 18);
        System.out.println("Updated product price and quantity.");

        // Verify update
        Product updated = productDAO.getProduct(searchId);
        System.out.println("Updated Product: " + updated.getName() + ", Price: " + updated.getPrice() + ", Quantity: " + updated.getQuantity());

        // Delete a product (delete product2)
        productDAO.deleteProduct(product2.getPid());
        System.out.println("Deleted product with id: " + product2.getPid());

        // Verify deletion
        Product deleted = productDAO.getProduct(product2.getPid());
        if (deleted == null) {
            System.out.println("Product successfully deleted.");
        } else {
            System.out.println("Product deletion failed.");
        }
    }
}
