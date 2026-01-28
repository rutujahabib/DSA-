import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();      // assignment statement (input) -> counts as 1
        boolean isPrime = true;      // assignment statement (assume prime) -> counts as 1

        if (num <= 1) {              // condition check -> counts as 1
            isPrime = false;         // assignment statement inside if -> counts as 1 (only if executed)
        }

        for (int i = 2; i <= num / 2; i++) {  // loop -> runs (num/2 - 1) times in worst case
            if (num % i == 0) {               // divisibility check -> executed each loop iteration
                isPrime = false;              // assignment inside loop -> executed if divisible
                break;                        // breaks loop if divisible
            }
        }

        if (isPrime) {                // condition check
            System.out.println("Prime Number");   // print statement
        } else {
            System.out.println("Not Prime Number"); // print statement
        }
    }
}

// Step count analysis (similar to Fibonacci):
// Outside loop: 
// 1 -> int num = sc.nextInt();
// 1 -> boolean isPrime = true
// 1 -> if (num <= 1)
// => total outside loop = 3 steps
//
// Inside loop (worst case, loop runs num/2 - 1 times):
// 1 -> loop comparison i <= num/2
// 1 -> if (num % i == 0) check
// => total inside loop = 2 * (num/2 - 1) ≈ n
//
// Total f(n) ≈ 3 + n
// Time Complexity = O(n)
