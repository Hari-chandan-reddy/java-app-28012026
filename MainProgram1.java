import java.util.*;

class MainProgram1{
	public static void main(String[] args){
		int[] subMarks = new int[5];
		
		Scanner scanner = new Scanner(System.in);
		
		for (int num = 0; num < 5; num++){
			System.out.print("Enter subject " + (num + 1) + " marks: ");
			subMarks[num] = scanner.nextInt();
		}
		
		Operations1 operations =new Operations1(1001 , "hari", "java full stack", subMarks);
		
		System.out.println();
		operations.showStudentInfo();
		
		System.out.println();
		operations.storeMarks(subMarks);
		System.out.println();
		
		operations.totalMarks(subMarks);
		System.out.println("Total Marks Obtained: " + operations.totalMarks);
		
		operations.percentageOfMarks();
		System.out.println("Percentage of marks obtained: " + operations.percentageOfMarks);
		
	}
}