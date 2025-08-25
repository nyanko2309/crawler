import java.util.ArrayList;

public class Database {

    private ArrayList<ArrayList<String>> arr;

    public Database() {
        // Initialize the 2D array with 3 rows, each row is an empty ArrayList
        arr = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            arr.add(new ArrayList<String>());
        }
    }


    // Add method to add item, price, and store at the end of each row
    public void additem(String item, String price, String store) {
        // Add item, price, and store to the corresponding row
        arr.get(0).add(item);   // Add item to row 0
        arr.get(1).add(price);  // Add price to row 1
        arr.get(2).add(store);  // Add store to row 2
    }

    // Print the 2D array for testing
    public void printArray() {
        int numColumns = arr.get(0).size(); // Assuming each row has the same number of columns

        // Loop through each column
        for (int i = 0; i < numColumns; i++) {
            String product = arr.get(0).get(i);  // Get product from row 0
            String price = arr.get(1).get(i);    // Get price from row 1
            String store = arr.get(2).get(i);    // Get store from row 2

            // Print in the format: product - price - store
            System.out.println(product + " - " + price + " - " + store);
        }

    }

}
