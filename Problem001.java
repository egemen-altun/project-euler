// Problem 1: Multiples of 3 or 5
// Add up all numbers below 1000 that are multiples of 3 or 5.
// Idea: loop through every number and check with the % operator.
// A number like 15 is only counted once because the check is "3 or 5".
public class Problem001 {
    public static void main(String[] args) {
        int total = 0;
        for (int n = 0; n < 1000; n++) {
            if (n % 3 == 0 || n % 5 == 0) {
                total += n;
            }
        }
        System.out.println(total);
    }
}
