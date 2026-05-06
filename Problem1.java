import java.util.Scanner;

public class Problem1 {
    
    public static int maxCyclicSubstringSum(String s) {
        int n = s.length();
        if (n == 0) return 0;

        int left = 0;
        int maxSum = 0;
        int currSum = 0;
        
        boolean[] inWindow = new boolean[26];

        for (int right = 0; right < 2 * n - 1; right++) {
            int charIdx = s.charAt(right % n) - 'a';
            int charVal = charIdx + 1;

            while (inWindow[charIdx]) {
                int leftCharIdx = s.charAt(left % n) - 'a';
                inWindow[leftCharIdx] = false;
                currSum -= (leftCharIdx + 1);
                left++;
            }

            inWindow[charIdx] = true;
            currSum += charVal;
            maxSum = Math.max(maxSum, currSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNext()) {
            String s = scanner.next();
            System.out.println(maxCyclicSubstringSum(s));
        }
        scanner.close();
    }
}