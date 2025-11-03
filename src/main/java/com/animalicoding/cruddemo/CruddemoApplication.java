package com.animalicoding.cruddemo;

import com.animalicoding.cruddemo.dao.StudentDAO;
import com.animalicoding.cruddemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);

	}

	//this will launch after spring Beans have been loaded
	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO)
	{
		return runner ->{
			//createStudent(studentDAO);
			createMultipleStudents(studentDAO);
			//readStudent(studentDAO);
			//queryForStudents(studentDAO);
			//queryForStudentsByLastName(studentDAO);
			//updateStudent(studentDAO);
			//deleteStudent(studentDAO);
			//deleteAllStudents(studentDAO);
		};
	}

	private void deleteAllStudents(StudentDAO studentDAO)
	{
		System.out.println("Deleting all Students");

		int numRowsDeleted = studentDAO.deleteAll();

		System.out.println("Deleted row count: " + numRowsDeleted);
	}

	private void deleteStudent(StudentDAO studentDAO)
	{
		int studentId = 3;

		System.out.println("Deleting student with id: " + studentId);
		studentDAO.delete(studentId);
	}

	private void updateStudent(StudentDAO studentDAO)
	{
		//retrieve student based on the id: primary key

		int studentId = 1;
		System.out.println("Getting student with id:" +studentId);
		Student student = studentDAO.findById(studentId);

		//change first name to "Scooby"

		System.out.println("Updating student ...");
		student.setFirstName("Scooby");

		//update the student
		studentDAO.update(student);
		//display the updated student
		System.out.println("Updated student: " +student);

	}

	private void queryForStudentsByLastName(StudentDAO studentDAO)
	{
		//get a list of students
		List<Student> theStudents = studentDAO.findByLastName("Duck");

		//display list of students
		for (Student tempStudent:theStudents)
		{
			System.out.println(tempStudent);
		}
	}

	private void queryForStudents(StudentDAO studentDAO)
	{
		// get a list of students
		List<Student> theStudents = studentDAO.findAll();

		for (Student tempStudent:theStudents)
		{
			System.out.println(tempStudent);
		}

		//display lists of students
	}

	private void readStudent(StudentDAO studentDAO)
	{
		//create a student object
		System.out.println("Creating new student object...");
		Student tempStudent = new Student("Daffy","Duck","daffy@animalicoding.com");
		//save the student
		System.out.println("Saving the student ...");

		studentDAO.save(tempStudent);
		//display id of the saved student
		int theId = tempStudent.getId();
		System.out.println("Saved student. Generated id: " + theId);

		//retrieve student based on the id: primary key
		System.out.println("Retrieving student with id: " + theId);
		Student myStudent = studentDAO.findById(theId);
		//display student
		System.out.println("Student found: " + myStudent);
	}

	private void createMultipleStudents(StudentDAO studentDAO)
	{

		//create multiple students
		System.out.println("Creating 3 student objects ...");

		Student tempStudent1 = new Student("John","Doe","john@animalicoding.com");
		Student tempStudent2 = new Student("Mary","Public","mary@animalicoding.com");
		Student tempStudent3 = new Student("Bonita","Applebum","bonita@animalicoding.com");
		//save student objects

		System.out.println("Saving the students ...");
		studentDAO.save(tempStudent1);
		studentDAO.save(tempStudent2);
		studentDAO.save(tempStudent3);

	}

	private void createStudent(StudentDAO studentDAO)
	{

		//create the student object
		System.out.println("Creating new student object ...");

		Student tempStudent = new Student("Paul","Doe","paul@animalicoding.com");
		//save the student object
		System.out.println("Saving the student ...");

		studentDAO.save(tempStudent);

		//display id of the saved student
		System.out.println("Saved student. Generated id: " + tempStudent.getId());
	}




}
