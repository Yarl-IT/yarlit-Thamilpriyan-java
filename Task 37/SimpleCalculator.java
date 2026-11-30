import java.util.Scanner;

class SimpleCalculator{
	public static void main(String[] args){
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter number 1: " );
		int num1 = input.nextInt();
		
		System.out.print("Enter number 2: ");
		int num2 = input.nextInt();
		
		System.out.println();
		
		System.out.println("Choose Operation:");
		System.out.println("1. Addition (+)");
		System.out.println("2. Substraction (-)");
		System.out.println("3. Multiplication (*)");
		System.out.println("4. Division (/)");
		System.out.print("Enter your choice: ");
		
		int choice = input.nextInt();
		double result; 
		
		switch(choice){
			case 1:
				result = num1 + num2;
				System.out.println("Result = " + result);
				break;
			case 2:
				result = num1 - num2;
				System.out.println("Result = " + result);
				break;
			case 3: 
				result = num1 * num2;
				System.out.println("Result = " + result);
				break;
			case 4:
				result = (double)num1 / num2;
				System.out.println("Result = " + result);
				break;
			default:
				System.out.println("Invalid choice");
		}
		
	}
}