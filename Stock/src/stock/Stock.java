/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package stock;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Stock {
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        
        writeStockDataFromUserInput(scanner);
        
        String[] products;
        int[] quantities;
        double[] prices;
        
        try 
        {
            ArrayList<String> productList = new ArrayList<>();
            ArrayList<Integer> quantityList = new ArrayList<>();
            ArrayList<Double> priceList = new ArrayList<>();
            
            BufferedReader reader = new BufferedReader(new FileReader("Stock.txt"));
            String line;
            
            while ((line = reader.readLine()) != null) 
            {
                if (line.trim().isEmpty()) continue;
                
                if (line.startsWith("-")) 
                {
                    String productLine = line.substring(2).trim();
                    String[] parts = productLine.split(" ");
                    
                    if (parts.length >= 2) 
                    {
                        StringBuilder productName = new StringBuilder();
                        for (int i = 0; i < parts.length - 1; i++) 
                        {
                            if (i > 0) productName.append(" ");
                            productName.append(parts[i]);
                        }
                        
                        int quantity = Integer.parseInt(parts[parts.length - 1]);
                        
                        String priceLine = reader.readLine();
                        if (priceLine != null) 
                        {
                            double price = Double.parseDouble(priceLine.trim());
                            
                            productList.add(productName.toString());
                            quantityList.add(quantity);
                            priceList.add(price);
                        }
                    }
                }
            }
            reader.close();
            
            products = productList.toArray(new String[0]);
            quantities = new int[quantityList.size()];
            prices = new double[priceList.size()];
            
            for (int i = 0; i < quantityList.size(); i++) 
            {
                quantities[i] = quantityList.get(i);
                prices[i] = priceList.get(i);
            }
            
            displayStockTable(products, quantities, prices);
            
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing number: " + e.getMessage());
        }
        
        scanner.close();
    }
    
    private static void writeStockDataFromUserInput(Scanner scanner) 
    {
        try 
        {
            PrintWriter writer = new PrintWriter(new FileWriter("Stock.txt"));
            
            System.out.println("Enter stock data (format: ProductName Quantity Price):");
            System.out.println("Enter 'done' when finished");
            
            while (true)
            {
                System.out.print("Enter product and quantity (e.g., 'Bread 13'): ");
                String input = scanner.nextLine().trim();
                
                if (input.equalsIgnoreCase("done")) 
                {
                    break;
                }
                
                if (!input.isEmpty()) 
                {
                    writer.println("- " + input);
                    
                    System.out.print("Enter price: ");
                    String priceInput = scanner.nextLine().trim();
                    writer.println(priceInput);
                }
            }
            
            writer.close();
            System.out.println("Data successfully written to Stock.txt");
            
        } catch (IOException e) 
        {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
    
    private static void displayStockTable(String[] products, int[] quantities, double[] prices) 
    {
        System.out.println("\nStock Inventory:");
        System.out.printf("| %-12s | %-8s | %-10s |\n", "Product Name", "Quantity", "Price");
        
        for (int i = 0; i < products.length; i++) 
        {
            System.out.printf("| %-12s | %-8d | %-10.2f |\n", 
                             products[i], quantities[i], prices[i]);
        }
        
    }
}