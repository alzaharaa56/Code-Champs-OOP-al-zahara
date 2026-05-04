package ObjectOrientedProgramming.OOPDemo.Services;

import ObjectOrientedProgramming.OOPDemo.Entities.Course;
import ObjectOrientedProgramming.OOPDemo.Entities.Department;
import ObjectOrientedProgramming.OOPDemo.Entities.Student;
import ObjectOrientedProgramming.OOPDemo.Entities.Teacher;
import ObjectOrientedProgramming.OOPDemo.Utils.Constants;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class StudentService {
    CourseService courseService = new CourseService();
    DepartmentService departmentService = new DepartmentService();
    PersonService personService = new PersonService();
    Department department = new Department();
    public List<Student> getStudent(){

        if (UniversityService.university.getStudentList() == null) {
            UniversityService.university.setStudentList(new ArrayList<>());
        }
        return UniversityService.university.getStudentList();
    }

    public Student addNewStudent(){
        Scanner scanner = new Scanner(System.in);
        System.out.println(" ** Adding new Student **");
        //object student class
        Student student = new Student();
        student.setId(UUID.randomUUID());

        personService.addNewPerson(student);



        System.out.println("Enter Department: ");
        String separtmentName = scanner.nextLine();
        student.setDepartment(separtmentName);
        student.setCourseList(courseService.addNewCourses());
        return student;
    }

    public List<Student> addNewStudents(){
        Scanner scanner = new Scanner(System.in);
        List<Student> studentsList = getStudent();
        Boolean continueFlag = true;
        while (continueFlag) {
            studentsList.add(addNewStudent());
            System.out.println(Constants.INPUT_EXIT_CONTINUE_MESSAGE_STUDENTS);
            if (scanner.nextLine().equalsIgnoreCase("q")) {
                continueFlag = false;
            }
        }
        return studentsList;
    }

    public void displayStudents(){
        if(getStudent().isEmpty()){
            System.out.println("There is no students");
        }else{
            for(Student std : getStudent()){
                personService.displayPerson(std);
            }
        }

    }
    public void displayStudentsByName(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter student Name: ");
        String name = scanner.nextLine();
        for (Student std : getStudent()) {
            if(std.getName().equalsIgnoreCase(name)){
                personService.displayPerson(std);}else{
                System.out.println(Constants.STUDENT_NOT_FOUND);

            }
        }

    }

    public Student updateStudent() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter student Name to update:");
        String name = scanner.nextLine();

        Student existingStudent = findStudentByName(name);

        if (existingStudent == null) {
            System.out.println("Student update has failed");
            return null;
        }

        System.out.println("Enter new Email:");
        String email = scanner.nextLine();

        System.out.println("Enter new Phone Number:");
        String phone = scanner.nextLine();

        System.out.println("Enter new Courses:");
        List<Course> newCourses = courseService.addNewCourses();

        existingStudent.setEmail(email);
        existingStudent.setPhoneNumber(phone);
        existingStudent.setCourseList(newCourses);

        System.out.println(Constants.STUDENT_UPDATED_SUCCESSFULLY);

        return existingStudent;
    }



    public Student findStudentByName(String stdName) {

        for (Student  stu: getStudent()) {
            if (stu.getName().equalsIgnoreCase(stdName)) {
                return stu;
            }
        }

        return null;
    }
    public Boolean removeStudent(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Student Name to Remove: ");
        Student StudentToRemove = findStudentByName(scanner.nextLine());
        Boolean status = getStudent().remove(StudentToRemove);
        System.out.println(status.equals(true){
            (   Constants.STUDENT_DELETED_SUCCESSFULLY : Constants.STUDENT_DELETED_SUCCESSFULLY));
        return status;}
    }


    public Boolean handleStudentMenu(Integer studentOptiopn) {
        switch (studentOptiopn) {
            case 1 -> {
                UniversityService.university.setStudentList(addNewStudents());
            }
            case 2 -> {
                updateStudent();
            }
            case 3 -> {
                removeStudent();

            }

            case 4 -> {
                System.out.println(getStudent().size());
                displayStudents();
            }

            case 5 -> {
                displayStudentsByName();
            }
            case 6->{
                return false;
            }
        }
        return true;
    }



}