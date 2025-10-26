import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        //input form user
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many numbers do you want? ");
        int n = scanner.nextInt();

        if(n <= 0){
            System.out.println("You insert at lest one number.");
            return;
        }

        double[] numbers = new double[n];

        for(int i = 0; i < n; i++){
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextDouble();
        }


        System.out.print("Enter operation(+, -, *, /) ");
        char op = scanner.next().charAt(0);

        double result = numbers[0];

        switch(op){
            case '+':
                for(int i = 1; i < n; i++){
                    result += numbers[i];
                }
                break;
            case '-':
                for(int i = 1; i < n; i++){
                    result -= numbers[i];
                }
                break;
            case '*':
                for(int i = 1; i < n; i++){
                    result *= numbers[i];
                }
                break;
            case '/':
                for(int i = 1; i < n; i++){
                    if(numbers[i] == 0){
                        System.out.println("Error: Division by zero!");
                        return;
                    }
                    result /= numbers[i];
                }
                break;

            default:
                System.out.println("Invalid operation!");
                return;
        }

        System.out.println("Result: " + result);


        scanner.close();

    }
}