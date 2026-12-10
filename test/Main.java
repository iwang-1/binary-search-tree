import implementation.*;
import java.util.*;

public class Main {
	static void check(boolean ok, String what) {
		if (!ok) throw new AssertionError(what);
	}

	public static void main(String[] args) throws Exception {
		BinarySearchTree<Integer, String> t = new BinarySearchTree<>(Integer::compare, 6);
		check(t.isEmpty() && t.toString().equals("EMPTY TREE"), "empty tree");

		t.add(50, "m").add(30, "c").add(70, "x").add(20, "a").add(40, "d").add(60, "q");
		check(t.size() == 6 && t.isFull(), "size and capacity");
		check(t.toString().equals("{20:a}{30:c}{40:d}{50:m}{60:q}{70:x}"), "inorder " + t);

		boolean full = false;
		try { t.add(80, "z"); } catch (TreeIsFullException e) { full = true; }
		check(full, "adding past the limit throws");

		check(t.find(40).getValue().equals("d") && t.find(99) == null, "find");
		check(t.getMinimumKeyValue().getKey() == 20 && t.getMaximumKeyValue().getKey() == 70, "min and max");
		check(t.getLeavesValues().toString().equals("[a, d, q]"), "leaves " + t.getLeavesValues());
		check(t.subTree(30, 60).toString().equals("{30:c}{40:d}{50:m}{60:q}"), "subtree " + t.subTree(30, 60));

		GetDataIntoArrays<Integer, String> keep = new GetDataIntoArrays<>();
		t.processInorder(keep);
		check(keep.getKeys().equals(Arrays.asList(20, 30, 40, 50, 60, 70)), "callback order");

		t.delete(50);
		check(t.find(50) == null && t.size() == 5, "delete a node with two children");
		t.delete(20).delete(70);
		check(t.toString().equals("{30:c}{40:d}{60:q}"), "delete leaves " + t);
		System.out.println("binary search tree checks passed");
	}
}
