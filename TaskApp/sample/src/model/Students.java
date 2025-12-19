package model;

public class Students extends User{
	
	private String course;

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	@Override
	public void display() {
			System.out.println("Student Id : "+getId()+" Student Name : "+getName()
			+" Student's Course : "+getCourse());
		
	}
	
	


}