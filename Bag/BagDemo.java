// Demonstrates how the Bag class works.
public class BagDemo {

	public static void main(String[] args) {
		// Create an empty bag of Strings.
		Bag<String> bag = new Bag<>();

		// Add items, including duplicates.
		bag.add("apple");
		bag.add("banana");
		bag.add("apple");
		bag.add("cherry");
		bag.add("apple");
		bag.add("banana");

		// Print the bag.
		System.out.println("Bag contents: " + bag);

		// Test contains().
		System.out.println("Contains apple? " + bag.contains("apple"));
		System.out.println("Contains grape? " + bag.contains("grape"));

		// Test count().
		System.out.println("Count of apple: " + bag.count("apple"));
		System.out.println("Count of banana: " + bag.count("banana"));
		System.out.println("Count of grape: " + bag.count("grape"));

		// Remove one cherry, then print again.
		System.out.println("\nRemoving one cherry...");
		bag.remove("cherry");
		System.out.println("Bag contents: " + bag);
		
		// Check the removed item.
		System.out.println("Contains cherry? " + bag.contains("cherry"));
		System.out.println("Count of cherry: " + bag.count("cherry"));
	}
}