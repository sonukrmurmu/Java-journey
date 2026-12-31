import java.util.Scanner;
public class profile{
    public static void main(String[] args) {
        System.out.printf("Enter the function u want to call");
        Scanner input = new Scanner(System.in);
        System.out.println("1 for for profile ");
        System.out.println("2 for calculator");
        System.out.println("3 for clasification of number");
        System.out.println("4 for palindrome and armstrong checking");
        int choice = input.nextInt();
        if(choice == 1){
            profile();
        }
        else if(choice == 2){
            calculator();
        }
        else if(choice == 3){
            classify();
        }
        else if(choice == 4){
            palindrome();
        }
        else{
            System.out.println("Enter a valid choice");
        }

    }

    public static void profile(){
        System.out.println("Enter yoour name ");
        Scanner input = new Scanner(System.in);
        final String name = input.nextLine();
        System.out.println("Enter you roll no");
        final int roll = input.nextInt();
        System.out.println("Enter your marks percentage");
        final float marks = input.nextFloat();
        System.out.printf("Name : %s\n",name);
        System.out.printf("Roll no is %d\n",roll);
        System.out.printf("Marks : .%2f\n",marks);
        System.out.printf(" %s | %d | %2f",name,roll,marks);
        if(marks>=70)
        {
            System.out.println("This mark is good ");
        }
        else{
            System.out.println("This marks is not good");
        }
    }

    public static void calculator(){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a operation to perform arthimatic operation");
        char op = input.next().charAt(0);
        input.nextLine();
        System.out.println("Enter two number to perform operation on");
        int first = input.nextInt();
        int second = input.nextInt();
        switch (op){
            case '+':
              System.out.printf("The result is %d\n",first+second);
              break;
            case '-':
              System.out.printf("The result is %d\n",first-second);
              break;
            case '*':
              System.out.printf("The result is %d\n",first*second);
              break;
            case '/':
              System.out.printf("The result is %.2f\n",(float)first/second);
              break;
            default :
              System.out.println("Enter a valid operation");  
        }       
    }

    public static void classify(){
        System.out.println("Enter a integer to find it whether it is positive or negative");
        Scanner input = new Scanner(System.in);
        int Integer = input.nextInt();
        if(Integer < 0){
            System.out.printf("It is a negative number\n");
            if(Integer % 2 == 0)
            {
                System.out.printf("It is a even number");
            }else{
                System.out.printf("It is odd number");
            }
        }
        else if(Integer == 0){
            System.out.printf("IT is a zero number and even number");
        }else{
            System.out.printf("It is a positive number");
            if(Integer % 2 == 0){
                System.out.printf("IT is a even number");
            }
            else{
                System.out.printf("It is a odd  number");
            }
        }
    }
     public static void palindrome(){
        System.out.printf("Enter a number to check for palindrome");
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int org = number,reverse=0,arm=0;
        int sumdigits= 0;
        for(;number != 0;){
            reverse = (reverse*10)+(number%10);
            sumdigits += number%10;
            number /= 10;
            arm++;
        }
        number = org;
        int armsum = 0;
        int a = arm;
        for(;arm != 0;arm--){
            armsum += (int)Math.pow(number%10,a);
            number /= 10;
        }
        boolean con; 
        if(reverse == org){
            con = true;
        }
        else{
            con = false;
        }
        boolean con2 = false;
        if(armsum == org){
            con2 = true;
        }
        System.out.printf("Sum is : %d\n",sumdigits);
        System.out.printf("Reverse is : %d\n",reverse);
        System.out.printf("Palindrome Status : %b\n",con);
        System.out.printf("Armstrong Status : %b",con2);
     }
}