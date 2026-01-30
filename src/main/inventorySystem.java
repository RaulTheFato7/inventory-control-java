package main;

import dao.ProductDAO;
import model.Product;

import java.util.Scanner;

public class inventorySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();
        int option = 0;

        while (option != 5) {
            System.out.println("\n=== Inventory System ===");
            System.out.println("1. Add Products");
            System.out.println("2. List Products");
            System.out.println("3. Update Products");
            System.out.println("4. Delete Products");
            System.out.println("5. Exit");
            System.out.print("Select an Option: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int qtd = sc.nextInt();

                    Product novo = new Product(name, price, qtd);
                    dao.register(novo);
                    break;

                case 2:
                    System.out.println("\n--- PRODUCT LIST ---");
                    for (Product p : dao.listing()) {
                        System.out.println(p);
                    }
                    break;

                case 3:
                    System.out.print("Enter the product ID to update: ");
                    int idAt = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Name: ");
                    String nameAt = sc.nextLine();
                    System.out.print("New Price: ");
                    double priceAt = sc.nextDouble();
                    System.out.print("New Quantity: ");
                    int qtdAt = sc.nextInt();

                    Product atualizado = new Product(nameAt, priceAt, qtdAt);
                    atualizado.setId(idAt);
                    dao.update(atualizado);
                    break;

                case 4:
                    System.out.print("Type product ID: ");
                    int idDel = sc.nextInt();
                    dao.delete(idDel);
                    break;

                case 5:
                    System.out.println("exiting...");
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        }
        sc.close();
    }
}
