import java.sql.*;

public class Launch {
    public static void main(String[] args) {
        try {
            // Obtain a connection from our utility class
            try (Connection connection = DBUtil.getConnection()) {
                System.out.println("Connected to MySQL successfully via DBUtil.");

                // Step 1: Insert 5 rows
                System.out.println("\n========== 1. INSERTING 5 PRODUCTS ==========");
                insertProducts(connection);

                // Step 2: Fetch and display all products
                System.out.println("\n========== 2. FETCHING ALL PRODUCTS ==========");
                fetchProducts(connection);

                // Step 3: Update a product (using DBUtil's executeUpdate helper)
                System.out.println("\n========== 3. UPDATING PRODUCT (ID = 1) ==========");
                updateProduct(1, true, 849.99, 25);
                fetchProducts(connection);

                // Step 4: Delete a product (using DBUtil's executeUpdate helper)
                System.out.println("\n========== 4. DELETING PRODUCT (ID = 5) ==========");
                deleteProduct(5);
                fetchProducts(connection);
            }
        } catch (SQLException e) {
            System.err.println("Database error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 1. CREATE / INSERT: Inserts 5 rows using PreparedStatement
     */
    public static void insertProducts(Connection connection) throws SQLException {
        String insertSQL = "INSERT INTO products (active, name, price, quantity, sku) VALUES (?, ?, ?, ?, ?)";

        Object[][] products = {
            {true, "Laptop", 899.99, 15, "SKU-LAP-101"},
            {true, "Wireless Mouse", 25.50, 50, "SKU-MOU-202"},
            {true, "Mechanical Keyboard", 75.00, 30, "SKU-KEY-303"},
            {false, "USB-C Hub", 34.99, 0, "SKU-HUB-404"},
            {true, "Gaming Monitor", 249.99, 20, "SKU-MON-505"}
        };

        try (PreparedStatement pstmt = connection.prepareStatement(insertSQL)) {
            for (Object[] prod : products) {
                pstmt.setBoolean(1, (Boolean) prod[0]);
                pstmt.setString(2, (String) prod[1]);
                pstmt.setDouble(3, (Double) prod[2]);
                pstmt.setInt(4, (Integer) prod[3]);
                pstmt.setString(5, (String) prod[4]);

                pstmt.executeUpdate();
            }
            System.out.println("Successfully inserted 5 products!");
        }
    }

    /**
     * 2. READ / FETCH: Retrieves and displays all rows from products table
     */
    public static void fetchProducts(Connection connection) throws SQLException {
        String selectSQL = "SELECT id, active, name, price, quantity, sku FROM products";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(selectSQL)) {

            System.out.printf("%-5s | %-8s | %-12s | %-22s | %-10s | %-10s%n",
                    "ID", "Active", "SKU", "Name", "Price", "Quantity");
            System.out.println("--------------------------------------------------------------------------------------");

            boolean hasRows = false;
            while (rs.next()) {
                hasRows = true;
                int id = rs.getInt("id");
                boolean active = rs.getBoolean("active");
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");
                String sku = rs.getString("sku");

                System.out.printf("%-5d | %-8b | %-12s | %-22s | $%-9.2f | %-10d%n",
                        id, active, sku, name, price, quantity);
            }

            if (!hasRows) {
                System.out.println("No records found in table 'products'.");
            }
        }
    }

    /**
     * 3. UPDATE: Uses DBUtil.executeUpdate() to modify active status, price, and quantity
     */
    public static void updateProduct(int id, boolean newActive, double newPrice, int newQuantity) throws SQLException {
        String updateSQL = "UPDATE products SET active = ?, price = ?, quantity = ? WHERE id = ?";
        
        // Notice how clean DBUtil makes parameter binding and execution:
        int rowsAffected = DBUtil.executeUpdate(updateSQL, newActive, newPrice, newQuantity, id);

        if (rowsAffected > 0) {
            System.out.println("Product ID " + id + " updated successfully.");
        } else {
            System.out.println("No product found with ID " + id + " to update.");
        }
    }

    /**
     * 4. DELETE: Uses DBUtil.executeUpdate() to delete a product by its ID
     */
    public static void deleteProduct(int id) throws SQLException {
        String deleteSQL = "DELETE FROM products WHERE id = ?";

        // Notice how clean DBUtil makes parameter binding and execution:
        int rowsAffected = DBUtil.executeUpdate(deleteSQL, id);

        if (rowsAffected > 0) {
            System.out.println("Product ID " + id + " deleted successfully.");
        } else {
            System.out.println("No product found with ID " + id + " to delete.");
        }
    }
}
