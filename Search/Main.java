import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] data = Utils.loadData("data.txt");

        System.out.print("Ізделетін санды енгізіңіз: ");
        int target = input.nextInt();

        // Линейлік іздеу
        long start = System.nanoTime();
        int linearIndex = LinearSearch.search(data, target);
        long end = System.nanoTime();

        System.out.println("\n--- Линейлік іздеу ---");
        System.out.println("Индекс: " + linearIndex);
        System.out.println("Уақыты: " + (end - start) + " ns");

        // Бинарлық іздеу үшін сұрыптау
        int[] sorted = Utils.sortData(data);

        start = System.nanoTime();
        int binaryIndex = BinarySearch.search(sorted, target);
        end = System.nanoTime();

        System.out.println("\n--- Бинарлық іздеу ---");
        System.out.println("Индекс: " + binaryIndex);
        System.out.println("Уақыты: " + (end - start) + " ns");

        System.out.println("\nСұрыпталған массив:");
        Utils.printArray(sorted);
    }
}