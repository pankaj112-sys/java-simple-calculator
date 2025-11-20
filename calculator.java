import java.util.Scanner;
public class calculator {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter a number: ");
        int a = s.nextInt();
        System.out.println("enter second number: ");
        int b = s.nextInt();
        System.out.println("please choose an operator: + , - ,*, /");
        char op = s.next().charAt(0);
        int result;
        switch (op) {
            case '+':
                result = a + b;
                System.out.println("The sum of two number is: " + result);
                break;
            case '-':
                result = a - b;
                System.out.println("The subtraction of two nuber is:  " + result);
                break;
            case '*':
                result = a * b;
                System.out.println("multiplecation if two numbers is: " + result);
                break;
            case '/':
                result = a / b;
                if (b != 0) {
                    System.out.println(" devision of two number is: " + result);

                } else {
                    System.out.println("not allow of this devide: ");
                }
                break;
            default:
                System.out.println("inailed number you have enterd");
                break;
        }
    }
}
