public class BagDemo {
	
	public static void main(String[] args) {
		// Create two bags.
		Bag<String> bag1 = new Bag<>();
		Bag<String> bag2 = new Bag<>();

		// Add items, including duplicates.
		bag1.add("apple");
		bag1.add("apple");
		bag1.add("pear");

		bag2.add("pear");
		bag2.add("pear");
		bag2.add("plum");
		bag2.add("fig");

		// Print the size of each bag.
		System.out.println("Bag 1: " + bag1 + " size = " + bag1.size());
		System.out.println("Bag 2: " + bag2 + " size = " + bag2.size());

		// Merge bag2 into bag1 and print the result.
		bag1.merge(bag2);
		System.out.println("Merged: " + bag1 + " size = " + bag1.size());

		// Build and print the bag of distinct items.
		Bag<String> unique = bag1.distinct();
		System.out.println("Distinct: " + unique + " size = " + unique.size());
	}
}