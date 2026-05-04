import java.util.LinkedList;

@SuppressWarnings("unchecked")
public class MyHashTable<K, V> {

    private class HashNode {
        K key;
        V value;

        public HashNode(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private LinkedList<HashNode>[] chainArray;
    private int M = 11;
    private int size = 0;

    public MyHashTable() {
        chainArray = (LinkedList<HashNode>[]) new LinkedList[M];
        for (int i = 0; i < M; i++) {
            chainArray[i] = new LinkedList<>();
        }
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % M;
    }

    public void put(K key, V value) {
        int index = hash(key);

        for (HashNode node : chainArray[index]) {
            if (node.key.equals(key)) {
                node.value = value;
                return;
            }
        }

        chainArray[index].add(new HashNode(key, value));
        size++;
    }

    public V get(K key) {
        int index = hash(key);

        for (HashNode node : chainArray[index]) {
            if (node.key.equals(key)) {
                return node.value;
            }
        }

        return null;
    }

    public V remove(K key) {
        int index = hash(key);

        for (HashNode node : chainArray[index]) {
            if (node.key.equals(key)) {
                chainArray[index].remove(node);
                size--;
                return node.value;
            }
        }

        return null;
    }

    public int size() {
        return size;
    }

    public void printBuckets() {
        for (int i = 0; i < M; i++) {
            System.out.println("Bucket " + i + ": " + chainArray[i].size());
        }
    }
}
