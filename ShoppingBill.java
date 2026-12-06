import java.util.Scanner;

class ShoppingBill{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter item price: ");
		int price = input.nextInt();
		System.out.print("Enter quantity: ");
		int quantity = input.nextInt();
		
		int total = price * quantity;
		
		if(total > 5000){
			System.out.println("Discount applied (10%)");
			double discount = total * 0.1;
			double bill = (double)total - discount;
			System.out.println("Total Bill Amount: " + bill);
		}
		else{
			System.out.println("Total Bill Amount: " + total);
		}
	}
}