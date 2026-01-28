public class Palindrome{
    public static void main(String[] args){
        int num = 1221; //assignment statement
        int temp = num; //assignment statement
        int rev = 0;  //assignment statement

        while(num != 0) {  //loop
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num/10;
        }

        if(temp == rev){
            System.out.println("Palidrome Exits"); //print
            System.out.println(temp); //extra
            System.out.println(rev); //extra
        }else{
            System.out.println("Palidrome Don't Exits"); //pint
        }
    }
}


// f(n) = 3 + d + 1
// f(n) = 4 + d
// f(n) = d
// d = log n
// Time Complexity = O(log n)

