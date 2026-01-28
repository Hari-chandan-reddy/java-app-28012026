class Operations1{
	int rollNumber;
	String name;
	String nameOfCourse;
	int totalMarks = 0;
	double percentageOfMarks;
	int[] Marks;
	
	Operations1(int rollNumber, String name, String nameOfCourse, int[] Marks){
		this.rollNumber = rollNumber;
		this.name = name;
		this.nameOfCourse = nameOfCourse;
		this.Marks = Marks;
	}
	
	void totalMarks(int[] subMarks){
		for(int marks : subMarks){
			totalMarks += marks;
		}
	}
	
	void percentageOfMarks(){
		percentageOfMarks = totalMarks / 5.0;
	}
	
	void  storeMarks(int[] subMarks){
		Marks = subMarks;
		System.out.println("Marks Successfully Stored.");
	}
	
	void showStudentInfo(){
		System.out.println("Roll Number: " + rollNumber);
		System.out.println("Student Name: " + name);
		System.out.println("Name of Course: " + nameOfCourse);
	}
}