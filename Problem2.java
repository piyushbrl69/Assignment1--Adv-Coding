import java.util.Arrays;
import java.util.Scanner;

public class Problem2 {

    public static long minTransformationCost(int n, long[] arr, long k) {
        if (n == 0) return 0;

      
        long rem = arr[0] % k;
        for (int i = 0; i < n; i++) {
            if (arr[i] % k != rem) {
                return -1;
            }
        }

        Arrays.sort(arr);
        long target = arr[n / 2];

        long totalOps = 0;
        for (int i = 0; i < n; i++) {
            totalOps += Math.abs(arr[i] - target) / k;
        }

        return totalOps;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            long[] arr = new long[n];
            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextLong();
            }
            long k = scanner.nextLong();

            System.out.println(minTransformationCost(n, arr, k));
        }
        scanner.close();
    }
}