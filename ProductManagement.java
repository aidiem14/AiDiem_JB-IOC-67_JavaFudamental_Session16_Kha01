package Kha01;

import java.util.HashMap;
import java.util.Scanner;

public class ProductManagement {
    static HashMap<Integer, Product> products = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Product Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display Products");
            System.out.println("5. Filter Products (Price > 100)");
            System.out.println("6. Total Value of Products");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addProduct(); break;
                case 2: editProduct(); break;
                case 3: deleteProduct(); break;
                case 4: displayProducts(); break;
                case 5: filterProducts(); break;
                case 6: totalValue(); break;
                case 0:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    //Chức năng thêm sản phẩm
    static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Product Price: ");
        double price = Double.parseDouble(sc.nextLine());

        products.put(id, new Product(id, name, price));
        System.out.println("Product added successfully.");
    }

    //Chức năng sửa sản phẩm
    static void editProduct() {
        System.out.print("Enter Product ID to edit: ");
        int id = Integer.parseInt(sc.nextLine());

        if (products.containsKey(id)) {
            System.out.print("Enter new Product Name: ");
            String newName = sc.nextLine();
            System.out.print("Enter new Product Price: ");
            double newPrice = Double.parseDouble(sc.nextLine());

            Product p = products.get(id);
            p.setName(newName);
            p.setPrice(newPrice);
            System.out.println("Product updated successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    //hức năng xóa sản phẩm
    static void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        if (products.containsKey(id)) {
            products.remove(id); // Xóa theo key (id)
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    //Chức năng hiển thị tất cả sản phẩm
    static void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Product list is empty.");
            return;
        }
        for (Product p : products.values()) {
            System.out.println(p.toString());
        }
    }

    //Chức năng lọc sản phẩm bằng Stream API
    static void filterProducts() {
        System.out.println("Products with price greater than 100:");
        products.values().stream()
                .filter(p -> p.getPrice() > 100) // Lọc điều kiện giá > 100
                .forEach(p -> System.out.println(p.toString())); // In ra kết quả
    }

    //Chức năng tính tổng tiền bằng Stream API
    static void totalValue() {
        double total = products.values().stream()
                .mapToDouble(Product::getPrice) // Chuyển đổi object thành giá tiền (double)
                .sum(); // Tính tổng
        System.out.println("Total value of products: " + total);
    }
}
