/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package loops;
import java.util.Scanner;
/**
 *
 * @author Student
 */
public class Loops {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
          
    System.out.println("Choose a program to run:");
    System.out.println("1. multiplication table generator");
    System.out.println("2. sum of all numbers calculator");
    System.out.println("3. factorial calculator");
    System.out.println("4. even or odd number identifier");
    System.out.println("5. reverse digits of a number generator");
    System.out.print("Enter your choice (1 to 5): ");
    int choice = input.nextInt();
    
     switch (choice) {
    case 1:
       multiplicationtablegenerator(input);
        break;
    case 2:
        sumofallnumberscalculator(input);
        break;   
    case 3:
        factorialcalculator(input);
        break;
    case 4:
        evenoroddnumberidentifier(input);
        break;
    case 5:
        reversedigitsofanumbergenerator(input);
        break;
    default:
        System.out.println("Invalid choice.");
        }
    input.close();
        }

    
        public static void multiplicationtablegenerator(Scanner input) {
            System.out.println("\nthis is the multiplication table generator");
            System.out.println("enter a number:");
            int multiple = input.nextInt();

      
            for (int i = 1; i <= 10; i++) {
            System.out.println(multiple + " x " + i + " = " + (multiple * i));
        }
        }
        public static void sumofallnumberscalculator(Scanner input) {
            System.out.println("\nsthis is the sum of all numbers calculator");
            System.out.print("Enter a number: "); 
            int naturalnum = input.nextInt();
        
            int i = 1;
            int sum = 0;
            while (i <= naturalnum){
            sum = sum + i;
            i++;
            System.out.println("\nsum =" + sum);
            }
        }
        public static void factorialcalculator(Scanner input) {
            System.out.println("\nthis is the factorial calculator");
            int fn = input.nextInt();
            int f = 1;
            long factorial = 1;
            
            do {
                factorial = factorial * f;
                f++;
            }
            while (f <= fn);
            System.out.println("factorial" + factorial);
}
        
     
        
        public static void evenoroddnumberidentifier(Scanner input){
            System.out.println("\nthis is the even or odd identifier");
            System.out.print("Enter a number: ");
            int N = input.nextInt();

            System.out.print("Even numbers: ");
            for (int i = 1; i <= N; i++) {
            if (i % 2 == 0) {
            System.out.print(i + " ");
        }
        }

            System.out.print("\nOdd numbers: ");
            for (int i = 1; i <= N; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");}
         
         
             }
        }
        public static void reversedigitsofanumbergenerator(Scanner input){
            System.out.println("\nreverse number generator");
            System.out.print("Enter a number: ");
            int num = input.nextInt();
            int reversed = 0;

            while (num != 0) {
            int digit = num % 10;      
            reversed = reversed * 10 + digit;
            num /= 10;               
        }

            System.out.println("Reversed: " + reversed);
    }
}
