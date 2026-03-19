package rw.business;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

import rw.entity.Product;

public class WarehouseBusiness {
    private static WarehouseBusiness instance;
    private final List<Product> productList;

    private WarehouseBusiness() {
        productList = new ArrayList<>();
    }

    public static WarehouseBusiness getInstance() {
        if (instance == null) {
            instance = new WarehouseBusiness();
        }
        return instance;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public boolean isProductIdIsExists(String productId) {
        return productList.stream().anyMatch(p -> p.getProductId().equalsIgnoreCase(productId));
    }

    private void printHeader() {
        System.out.println("+--------+--------------------+------------+--------+---------------+");
        System.out.println("| Ma SP  |       Ten SP       |     Gia    |   SL   |  Danh muc SP  |");
        System.out.println("+--------+--------------------+------------+--------+---------------+");
    }

    private void printFooter() {
        System.out.println("+--------+--------------------+------------+--------+---------------+");
    }

    public void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        printHeader();
        productList.forEach(Product::displayData);
        printFooter();
    }

    public void addProduct(Scanner scanner) {
        Product product = new Product();
        String productId;
        do {
            productId = Product.inputProductId(scanner);
            if (isProductIdIsExists(productId)) {
                System.out.println("Ma san pham da ton tai");
            }
        } while (isProductIdIsExists(productId));
        product.setProductId(productId);
        product.setProductName(Product.inputProductName(scanner));
        product.setPrice(Product.inputPrice(scanner));
        product.setQuantity(Product.inputQuantity(scanner));
        product.setCategory(Product.inputCategory(scanner));

        productList.add(product);
        System.out.println("Them san pham thanh cong!");
    }

    public void updateProduct(Scanner scanner) {
        System.out.print("Nhap ma san pham can cap nhat: ");
        String productId = scanner.nextLine().trim();

        Optional<Product> optionalProduct = productList.stream()
                .filter(product -> product.getProductId().equalsIgnoreCase(productId))
                .findFirst();

        if (optionalProduct.isEmpty()) {
            System.out.println("Ma san pham khong ton tai");
            return;
        }

        Product product = optionalProduct.get();

        System.out.print("Nhap ten moi (bo trong neu khong cap nhat): ");
        String newName = scanner.nextLine().trim();
        if (!newName.isEmpty()) {
            product.setProductName(newName);
        }

        while (true) {
            try {
                System.out.print("Nhap gia moi (bo trong neu khong cap nhat): ");
                String newPrice = scanner.nextLine().trim();
                if (newPrice.isEmpty()) {
                    break;
                }
                double price = Double.parseDouble(newPrice);
                if (price > 0) {
                    product.setPrice(price);
                    break;
                }
                System.out.println("Gia phai lon hon 0");
            } catch (NumberFormatException e) {
                System.out.println("Gia khong hop le");
            }
        }

        while (true) {
            try {
                System.out.print("Nhap so luong moi (bo trong neu khong cap nhat): ");
                String newQuantity = scanner.nextLine().trim();
                if (newQuantity.isEmpty()) {
                    break;
                }
                int quantity = Integer.parseInt(newQuantity);
                if (quantity >= 0) {
                    product.setQuantity(quantity);
                    break;
                }
                System.out.println("So luong khong duoc am");
            } catch (NumberFormatException e) {
                System.out.println("So luong khong hop le");
            }
        }

        System.out.print("Nhap danh muc moi (bo trong neu khong cap nhat): ");
        String newCategory = scanner.nextLine().trim();
        if (!newCategory.isEmpty()) {
            product.setCategory(newCategory);
        }

        System.out.println("Cap nhat thanh cong");
    }

    public void deleteProduct(Scanner scanner) {
        System.out.print("Nhap ma san pham can xoa: ");
        String productId = scanner.nextLine().trim();

        boolean removed = productList.removeIf(product -> product.getProductId().equalsIgnoreCase(productId));
        if (removed) {
            System.out.println("Xoa thanh cong");
        } else {
            System.out.println("Ma san pham khong ton tai");
        }
    }

    public void searchProductByName(Scanner scanner) {
        System.out.print("Nhap tu khoa tim kiem: ");
        String keyword = scanner.nextLine().trim().toLowerCase();

        List<Product> result = productList.stream()
                .filter(product -> product.getProductName().toLowerCase().contains(keyword))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Khong tim thay san pham phu hop");
            return;
        }
        printHeader();
        result.forEach(Product::displayData);
        printFooter();
        System.out.println("Tong so luong tim thay: " + result.size());
    }

    public void sortByPriceAsc() {
        if (productList.isEmpty()) {
            System.out.println("Danh sach rong");
            return;
        }

        List<Product> sortedList = productList.stream()
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .collect(Collectors.toList());

        printHeader();
        sortedList.forEach(Product::displayData);
    }

    public void filterLowStock() {
        List<Product> lowStockList = productList.stream()
                .filter(product -> product.getQuantity() < 5)
                .collect(Collectors.toList());

        if (lowStockList.isEmpty()) {
            System.out.println("Khong co san pham sap het hang");
            return;
        }

        printHeader();
        lowStockList.forEach(Product::displayData);
        printFooter();
    }
}
