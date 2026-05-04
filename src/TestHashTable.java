import java.util.Random;

public class TestHashTable {
    public static void main(String[] args) {

        MyHashTable<MyTestingClass, String> table = new MyHashTable<>();

        Random rand = new Random();

        // добавляем 10000 элементов
        for (int i = 0; i < 10000; i++) {
            int id = rand.nextInt(100000);
            String name = "Name" + rand.nextInt(1000);

            MyTestingClass key = new MyTestingClass(id, name);
            table.put(key, "Student" + i);
        }

        // вывод распределения
        table.printBuckets();

        // проверка размера
        System.out.println("Total size: " + table.size());
    }
}