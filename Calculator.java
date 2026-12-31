import java.util.Scanner;
public class Calculator{
    public static void main(String [] args){
        System.out.println("Enter the first number");
        Scanner scan = new Scanner(System.in);
        int first_Number = scan.nextInt();
        System.out.println("Enter the second number" + System.in);
        int second_number = scan.nextInt(); 
        int result = first_Number+ second_number;
        scan.nextLine();
        //it is clear the buffer by taking leftover \n by previous input
        System.out.println("The result is " + result); 
        System.out.println("my name is " + scan.nextLine());

    }
}