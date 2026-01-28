import java.util.*;

class MainProgram{
	public static void main(String[] args){
		int rollNum;
		String nameOfStudent;
		String course;
		int[] subjectMarks = new int[5];
		
		Operations operations = new Operations();
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter your roll number: ");
		rollNum = scanner.nextInt();
		System.out.print("Enter your name: ");
		nameOfStudent = scanner.nextLine();
		scanner.next();
		System.out.print("Enter your course: ");
		course = scanner.nextLine();
		scanner.nextLine();
		
		for(int num = 0; num < 5; num++){
			System.out.print("Enter your subject " + (num + 1) + " marks: ");
			subjectMarks[num] = scanner.nextInt();
		}
		
		operations.totalMarks(subjectMarks);
		System.out.print("Total marks obtained " + operations.totalMarks);
		
		System.out.println();
		
		operations.percentageOfMarks();
		System.out.print("Percentage of marks obtained " + operations.percentageOfMarks);
		
		System.out.println();
		//operations.percentageOfMarks();
		/*for(int num = 0; num < 5; num++){
			System.out.println(subjectMarks[num]);
		}*/
		
		
	}
}