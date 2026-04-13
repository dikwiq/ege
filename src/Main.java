import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("26.txt"));

        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(br.readLine());
            set.add(arr[i]);
        }

        int count = 0;
        int maxAvg = 0;

        // перебор всех пар
        for (int i = 0; i < N; i++) {
            if (arr[i] % 2 != 0) continue; // только чётные

            for (int j = i + 1; j < N; j++) {
                if (arr[j] % 2 != 0) continue;

                int sum = arr[i] + arr[j];

                // проверяем, что среднее целое
                if (sum % 2 == 0) {
                    int avg = sum / 2;

                    if (set.contains(avg)) {
                        count++;
                        maxAvg = Math.max(maxAvg, avg);
                    }
                }
            }
        }

        System.out.println(count + " " + maxAvg);
    }
}