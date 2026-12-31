import java.util.Scanner;
public class profile{
    public static void main(String[] args) {
        System.out.printf("Enter the function u want to call");
        Scanner input = new Scanner(System.in);
        System.out.println("1 for for profile ");
        System.out.println("2 for calculator");
        int choice = input.nextInt();
        if(choice == 1){
            profile();
        }
        else if(choice == 2){
            calculator();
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
              System.out.printf("The result is .2%f%\n",first/second);
            default :
              System.out.println("Enter a valid operation");  
        } 

        
    }
}