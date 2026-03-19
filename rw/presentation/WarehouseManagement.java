package rw.presentation;

import java.util.Scanner;
import rw.business.WarehouseBusiness;

public class WarehouseManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        WarehouseBusiness warehouseBusiness = WarehouseBusiness.getInstance();
        int choice = 0;
        do {
            System.out.println("********************* QUAN LY KHO HANG *********************");
            System.out.println("1. Hien thi danh sach san pham");
            System.out.println("2. Them moi san pham ");
            System.out.println("3. Cap nhat thong tin san pham theo ma");
            System.out.println("4. Xoa san pham theo ma");
            System.out.println("5. Tim kiem san pham theo ten");
            System.out.println("6. Canh bao san pham sap het hang");
            System.out.println("7. Sap xep san pham theo gia tang dan");
            System.out.println("8. Thoat");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    warehouseBusiness.displayProducts();
                    break;
                case 2:
                    do {
                        warehouseBusiness.addProduct(sc);
                        System.out.print("Ban co muon tiep tuc them khong? (Y/N): ");
                    } while (sc.nextLine().trim().equalsIgnoreCase("Y"));
                    break;
                case 3:
                    warehouseBusiness.updateProduct(sc);
                    break;
                case 4:
                    warehouseBusiness.deleteProduct(sc);
                    break;
                case 5:
                    warehouseBusiness.searchProductByName(sc);
                    break;
                case 6:
                    warehouseBusiness.filterLowStock();
                    break;
                case 7:
                    warehouseBusiness.sortByPriceAsc();
                    break;
                case 8:
                    System.out.println("Ket thuc chuong trinh!");
                    break;
                default:
                    break;
            }
        } while (choice != 8);
    }
}
