public class ReverseNumber{
    public static void main(String args[]){
        int num = 12345;    // assignment statement
        int rev = 0;        // assignment statement

        while(num != 0){   //loop
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
        System.out.println(rev);  //print
    }
}

//f(n) = 2 + d + 1
//f(n)= 3 + d
// d = log n
// Time Complexity = O(log n)