import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class GroceryInventoryApp {
    static final String DB_URL = "jdbc:mysql://localhost:3306/GroceryDB";
    static final String USER = "root";
    static final String PASS = "root";
    static Connection conn;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            while (true) {
                System.out.println("\n--- Grocery Inventory Menu ---");
                System.out.println("1. Add Item");
                System.out.println("2. View Items");
                System.out.println("3. Update Item");
                System.out.println("4. Delete Item");
                System.out.println("5. Exit");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        addItems();
                        break;
                    case 2:
                        viewItems();
                        break;
                    case 3:
                        updateItems();
                        break;
                    case 4:
                        deleteItem();
                        break;
                    case 5:
                        closeResources();
                        System.out.println("Exiting Grocery Inventory. Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void addItems() {
        try {
            System.out.print("Enter product code: ");
            int code = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();
            sc.nextLine(); 
            System.out.print("Enter unit (kg, pcs, etc.): ");
            String unit = sc.nextLine();

            String sql = "INSERT INTO groceries (product_code, name, quantity, unit) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, code);
                ps.setString(2, name);
                ps.setInt(3, qty);
                ps.setString(4, unit);
                ps.executeUpdate();
                System.out.println("Item added successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void viewItems() {
        String sql = "SELECT * FROM groceries";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\nGrocery List:");
            while (rs.next()) {
                System.out.printf("ID: %d | Code: %d | %s - %d %s\n",
                        rs.getInt("id"),
                        rs.getInt("product_code"),
                        rs.getString("name"),
                        rs.getInt("quantity"),
                        rs.getString("unit"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void updateItems() {
        try {
            System.out.print("Enter item ID to update: ");
            int id = sc.nextInt(); sc.nextLine();
            System.out.print("Enter new product code: ");
            int code = sc.nextInt(); sc.nextLine();
            System.out.print("Enter new name: ");
            String name = sc.nextLine();
            System.out.print("Enter new quantity: ");
            int qty = sc.nextInt(); sc.nextLine();
            System.out.print("Enter new unit: ");
            String unit = sc.nextLine();

            String sql = "UPDATE groceries SET product_code=?, name=?, quantity=?, unit=? WHERE id=?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, code);
                stmt.setString(2, name);
                stmt.setInt(3, qty);
                stmt.setString(4, unit);
                stmt.setInt(5, id);
                int rows = stmt.executeUpdate();
                System.out.println(rows > 0 ? "Item updated." : "Item ID not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void deleteItem() {
        try {
            System.out.print("Enter item ID to delete: ");
            int id = sc.nextInt(); 
            sc.nextLine();

            String sql = "DELETE FROM groceries WHERE id=?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Item deleted." : "Item ID not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void closeResources() {
        try {
            if (conn != null) {
                conn.close();
                System.out.println("Database connection closed.");
            }
            if (sc != null) {
                sc.close();
            }
        } catch (SQLException se) {
            se.printStackTrace();
        }
    }
}



    



    
                
                    
            

   