class Operations{
	int totalMarks = 0;
	double percentageOfMarks;
	
	void totalMarks(int[] subMarks){
		for(int num = 0; num < 5; num++){
			totalMarks += subMarks[num];
		}
	}
	
	void percentageOfMarks(){
		percentageOfMarks = ((totalMarks / 500.0) * 100);
	}
}