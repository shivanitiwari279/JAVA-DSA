package basics;

import java.util.Scanner;

public class Largest {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
         int a = input.nextInt();
         int b = input.nextInt();
         int c = input.nextInt();

         int max = a;
        if (b > max) {
            System.out.println("The largest number is "+b);
            max=b;
        }
        else if (c > max){
            System.out.println("The largest number is "+max);
            max=c;
        }
        else {
            System.out.println("The largest number is "+max);
        }

//        if (a>b && a>c) {
//            System.out.println("The largest number is " +a);
//        }
//        else if (b>a && b>c) {
//            System.out.println("The largest number is " +b);
//        }
//        else if (c>a && c>b) {
//            System.out.println("The largest number is " +c);
//        }
//        else {
//            System.out.println("All are the same " );
//        }
    }
}
