package util;

import java.io.IOException;
import java.util.Scanner;

import Exceptions.InvalidInputException;
import Exceptions.TaskMissingException;
import model.Students;
import service.TaskManager;

public class Main{


	public static void main(String[] args) throws IOException {
		boolean check = true;

		TaskManager obj = new TaskManager();
		obj.loadTasks();

		Students st=new Students();
		st.setId(1);
		st.setName("archana");
		st.setCourse("SpringBoot");
		st.display();
		
		
		
		
		while (check) {
			System.out.println("Task Application: \n---------------------------------\n1 . add Task \n2 . View all Tasks "
					+ "\n3 . Search Task \n4 . Exit \n---------------------------------");
			Scanner sc = new Scanner(System.in);
			System.out.println("Select an option to continue!");
			int option = sc.nextInt();

			if (option == 1) {
				System.out.println("Give us a task!");
				
				String name=sc.next();
				
				System.out.println("Enter the task's priority!");
				
				String priority=sc.next();

				obj.addTask(name,priority);

			} else if (option == 2) {
					obj.viewAllTasks();
				
			} else if (option == 3) {
				
				System.out.println("Give us a keyword to serach task!");
				
				String key=sc.next();
				
				if(!obj.serachTasks(key)) {
					try {
						throw new TaskMissingException("Given Task is not found!");
					}
					catch(TaskMissingException e) {
						e.printStackTrace();
					}
				}
				else {
					System.out.println("task available!");
				}

			} else if (option == 4) {
				obj.saveFileOnExit();
				check = false;
			} else {
				try {
					throw new InvalidInputException("Enter a Valid Input!");
				}
				catch(InvalidInputException e) {
					e.printStackTrace();
				}
			}
		}
	}

}
