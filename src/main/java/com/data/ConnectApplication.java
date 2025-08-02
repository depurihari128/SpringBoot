package com.data;

import com.data.Dao.StudentDao;
import com.data.Entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ConnectApplication {

	public static void main(String[] args) {

		SpringApplication.run(ConnectApplication.class, args);
	}
	@Bean
	public CommandLineRunner commandLineRunner(StudentDao studentDao){
		return runner -> {
//			createStudent(studentDao);
			createMultipleStudents(studentDao);
//			queryForStudentsByLastName(studentDao);
//			readStudent(studentDao);
		};
	}

	private void queryForStudentsByLastName(StudentDao studentDao) {
		System.out.println("LastName....");
		Student loss= new Student("Mahresh","Depuri","mahesh111@gmail.com");
		studentDao.save(loss);

	}

	private void readStudent(StudentDao studentDao) {
		System.out.print("create databases");
		Student tempStudent=new Student("Mahresh","Depuri","mahesh111@gmail.com");
		System.out.println("Save the code.....");
		studentDao.save(tempStudent);
		System.out.println("display the saved student of id");
		int theId=tempStudent.getId();
		System.out.println( theId);
		Student myStudent=studentDao.findById(theId);
		System.out.println(myStudent);
	}

	private void createMultipleStudents(StudentDao studentDao) {
		Student TempStudent1=new Student("krishna","d","depuri111@gmail.com");
		Student TempStudent2=new Student("HK","DH","depuri111@gmail.com");
		Student TempStudent3=new Student("cantroller","ramesh","depuri111@gmail.com");
		System.out.println("save the data...");
		studentDao.save(TempStudent1);
		studentDao.save(TempStudent2);
		studentDao.save(TempStudent3);
		System.out.println("Svae the data .....");
	}


	private void createStudent(StudentDao studentDao){
		//create student object
		System.out.println("creating the object");
		Student TempStudent=new Student("Hari","krishna","hari128@gmail.com");
		System.out.println("save the data...");
		studentDao.save (TempStudent);
		/// display    the student data.
		System.out.println("save the data simple maner"+TempStudent.getId());
	}
}
