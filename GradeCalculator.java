import java.util.Scanner;

class GradeCalculator{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter marks for subject 1: ");
		int mark1 = input.nextInt();
		
		System.out.print("Enter marks for subject 2: ");
		int mark2 = input.nextInt();
		
		System.out.print("Enter marks for subject 3: ");
		int mark3 = input.nextInt();
		
		int total = mark1 + mark2 + mark3;
		
		double average = (double)total/3;
		
		if(average >= 75){
			System.out.println("Grade: A");
		}
		else if(average > 65){
			System.out.println("Grade: B");
		}
		else if(average > 55){
			System.out.println("Grade: C");
		}
		else if(average > 40){
			System.out.println("Grade: S");
		}
		else{
			System.out.println("Grade: F");
		}
		
	}
}