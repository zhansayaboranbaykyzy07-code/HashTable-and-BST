public class TestBST {
    public static void main(String[] args) {

        BST<Integer, String> tree = new BST<>();

        tree.put(5, "A");
        tree.put(2, "B");
        tree.put(8, "C");
        tree.put(1, "D");
        tree.put(3, "E");

        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() +
                    " and value is " + elem.getValue());
        }

        System.out.println("Size: " + tree.size());
    }
}