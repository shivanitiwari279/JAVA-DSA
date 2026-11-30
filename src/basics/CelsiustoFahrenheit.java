package basics;

import java.util.Scanner;

public class CelsiustoFahrenheit {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the temperature in Celsius :");
        int c = sc.nextInt();

        float f = (c*9/5) +32;
        System.out.print("The temperature in Fahrenheit is:"+f+"F");
    }
}
