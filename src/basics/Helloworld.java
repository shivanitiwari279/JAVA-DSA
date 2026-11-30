package basics;

import java.util.Scanner;

public class Helloworld {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number:");
        int n= sc.nextInt();
//        String n= sc.nextLine();
        System.out.println("The number is:"+n);
    }
}
