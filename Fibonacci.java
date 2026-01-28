public class Fibonacci{
    public static void main(String[] args){
        int n = 10;   //assignment statement
        int a=0, b=1;  //assignment statement
        for(int i = 1; i<=n; i++){  //loop
            System.out.print(a+" "); //print
            int c = a + b;
            a = b;
            b = c;
        }

    }
}


// f(n) = 2 + n 
// f(n) = n
// Time Complexity = O(n)