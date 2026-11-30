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
}
