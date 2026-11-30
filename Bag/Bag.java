import java.util.HashMap;
import java.util.Map;

// A generic bag that allows duplicate items.
public class Bag<T> {

	// Maps each item to how many times it appears.
	private final Map <T, Integer> items = new HashMap<>();

	// Adds one occurrence of the item to the bag.
	public void add(T item) {
		items.put(item, items.getOrDefault(item, 0) + 1);
	}

	// Returns the bag contents as text, like {apple=2}.
	@Override
	public String toString() {
		return items.toString();
	}
    
	// Removes one occurrence of the item, if it exists.
	// Deletes the item entirely when its last copy is removed.
	public void remove(T item) {
		Integer current = items.get(item);

		if (current == null) { return; }

		if (current == 1) {
			items.remove(item);
		} else {
			items.put(item, current-1);
		}
	}

	// Returns true if the item is in the bag.
	public boolean contains(T item) {
		return items.containsKey(item);
	}

	// Returns how many times the item appears, or 0 if absent.
	public int count(T item) {
		return items.getOrDefault(item, 0);
	}
	
	// Returns the total number of elements, counting duplicates.
	public int size() {
		int total = 0;
		// Loop over each item's count and add it to total.
		for (int count : items.values()) {
			total += count;
		}
		return total;
	}

	// Adds every element of otherBag into this bag.
	public void merge(Bag<T> otherBag) {
		// Copy first so merging a bag with itself does not break the loop.
		Map<T, Integer> otherItems = new HashMap<>(otherBag.items);
		// Loop through the other Bag and add its copies to this bag
		for(Map.Entry<T, Integer> entry : otherItems.entrySet()) {
			items.put(entry.getKey(), count(entry.getKey()) + entry.getValue());
		}
	}

	// Returns a new bag with one copy of each different element.
	public Bag<T> distinct() {
		Bag<T> result = new Bag<>();
		//Loop through the unique items add add just one copy to the new bag
		for (T item : items.keySet()) {
			result.add(item);
		}
		return result;
	}
}