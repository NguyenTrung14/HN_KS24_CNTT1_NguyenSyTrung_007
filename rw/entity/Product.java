package rw.entity;

import java.util.Scanner;

public class Product {
    private String productId;
    private String productName;
    private double price;
    private int quantity;
    private String category;

    public Product() {
    }

    public Product(String productId, String productName, double price, int quantity, String category) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setProductId(String productId) {
        if (productId != null && productId.matches("P\\d{3}")) {
            this.productId = productId;
        }
    }

    public void setProductName(String productName) {
        if (productName != null && !productName.trim().isEmpty()) {
            this.productName = productName.trim();
        }
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        }
    }

    public void setCategory(String category) {
        if (category != null) {
            this.category = category.trim();
        }
    }

    public static String inputProductId(Scanner scanner) {
        while (true) {
            System.out.print("Moi ban nhap ma san pham (Pxxx): ");
            String input = scanner.nextLine().trim();
            if (input != null && input.matches("P\\d{3}")) {
                return input;
            }
            System.out.println("Ma san pham khong hop le. Vui long nhap lai!");
        }
    }

    public static String inputProductName(Scanner scanner) {
        while (true) {
            System.out.print("Moi ban nhap ten san pham: ");
            String input = scanner.nextLine().trim();
            if (!input.trim().isEmpty() && input != null) {
                return input;
            }
            System.out.println("Ten san pham khong duoc de trong. Vui long nhap lai!");
        }
    }

    public static double inputPrice(Scanner scanner) {
        while (true) {
            System.out.print("Moi ban nhap gia san pham: ");
            double input = Double.parseDouble(scanner.nextLine().trim());
            if (input > 0) {
                return input;
            }
            System.out.println("Gia san pham phai lon hon 0. Vui long nhap lai!");
        }
    }

    public static int inputQuantity(Scanner scanner) {
        while (true) {
            System.out.print("Moi ban nhap so luong ton kho: ");
            int input = Integer.parseInt(scanner.nextLine().trim());
            if (input >= 0) {
                return input;
            }
            System.out.println("So luong ton khong duoc am. Vui long nhap lai!");
        }
    }

    public static String inputCategory(Scanner scanner) {
        while (true) {
            System.out.print("Moi ban nhap danh muc san pham: ");
            String input = scanner.nextLine().trim();
            if (input != null) {
                return input;
            }
            System.out.println("Danh muc san pham khong duoc de trong. Vui long nhap lai!");
        }
    }

    public void inputData(Scanner scanner) {
        this.productId = inputProductId(scanner);
        this.productName = inputProductName(scanner);
        this.price = inputPrice(scanner);
        this.quantity = inputQuantity(scanner);
        this.category = inputCategory(scanner);
    }

    public void displayData() {
        System.out.printf("| %-8s | %-20s | %12.2f | %8d | %-15s | %n", productId, productName, price, quantity,category);
    }

}
