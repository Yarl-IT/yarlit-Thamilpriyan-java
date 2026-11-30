import java.util.Scanner;

class ATM{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		int balance = 10000;
		char anotherOperation;
		
		do{
			System.out.println("--- ATM MENU ---");
			System.out.println("1. Check Balance");
			System.out.println("2. Deposite");
			System.out.println("3. Withdraw");
			System.out.print("Choose option: ");
			int choice = input.nextInt();
			
			switch(choice){
				case 1: 
					System.out.println("Balance: "+balance);
					break;
					
				case 2: 
					System.out.print("Enter deposite amount: ");
					int deposite = input.nextInt();
					
					if(deposite > 0){
						balance = balance + deposite;
						System.out.println("Updated Balance: " + balance);
					} else{
						System.out.println("Invalid Amount");
					}	
					break;
					
				case 3: 
					System.out.print("Enter withdraw amount: ");
					int withdraw = input.nextInt();
					
					if(withdraw <=0){
						System.out.println("Invalid Amount");
					}
					else if (withdraw > balance){
						System.out.println("Insufficient Balance");
					}
					else{
						balance = balance - withdraw;
						System.out.println("Updated Balance: " + balance);
					}
					break;
				default:
					System.out.println("Invalid choice");
			}
			
			System.out.print("Do you want another operation? (y/n): ");
			anotherOperation = input.next().charAt(0);
			System.out.println();
		}
		
		while ( anotherOperation == 'y');
		System.out.print("Thank you! Have a nice day.");
		input.close();
	}
}