// Problem 2: Even Fibonacci numbers
// Add up the even Fibonacci numbers that do not go over 4 million.
// Idea: keep two numbers, a and b, and move them forward one step at a time.
// Each time, if a is even, add it to the total.
public class Problem002 {
    public static void main(String[] args) {
        int a = 1;
        int b = 2;
        int total = 0;
        while (a <= 4000000) {
            if (a % 2 == 0) {
                total += a;
            }
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println(total);
    }
}
