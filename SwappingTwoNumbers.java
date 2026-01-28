public class SwappingTwoNumbers{
    public static void main(String args[]){
        int no1 = 10; //assignment statement
        int no2 = 20; //assignment statement

        int temp = no1; //assignment statement
        no1 = no2; //assignment statement
        no2 = temp; //assignment statement

        System.out.println("No1: "+no1); //print statement
        System.out.println("No1: "+no2); //print statement
    }
}

//C:\Users\Rutuja Habib\Desktop\java-cybersuccess\DSA>java SwappingTwoNumbers
//No1: 20
//No1: 10

//f(n) = 5 (assigment) + 2 (print) = 7
//f(n) = 7 Units time
//f(n) = 1