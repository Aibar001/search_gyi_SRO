import java.io.*;
import java.util.*;

public class Utils {

    public static int[] loadData(String filename) {
        List<Integer> list = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File(filename))) {
            while (scanner.hasNextInt()) {
                list.add(scanner.nextInt());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл табылмады!");
        }

        return list.stream().mapToInt(i -> i).toArray();
    }

    public static int[] sortData(int[] arr) {
        int[] copy = arr.clone();
        Arrays.sort(copy);
        return copy;
    }

    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}