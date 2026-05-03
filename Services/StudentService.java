package ObjectOrientedProgramming.OOPDemo.Services;

import ObjectOrientedProgramming.OOPDemo.Entities.ParentEntity;
import ObjectOrientedProgramming.OOPDemo.Entities.Student;
import ObjectOrientedProgramming.OOPDemo.Utils.Constants;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class StudentService {
    static CourseService courseService = new CourseService();
    static DepartmentService departmentService = new DepartmentService();
    private static ParentEntity existingStu;


    public static Student addNewStudent() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" ** Adding new Student **");
        //object student class
        Student student = new Student();
        student.setId(UUID.randomUUID());

        System.out.println("Enter student Name: ");
        String stdName = scanner.nextLine();

        System.out.println("Departments List");
        UniversityService.university.displayDepartments();

        System.out.println("Enter Department: ");
        student.setDepartment(departmentService.addNewDepartment());

        student.setCourseList(student.getDepartment().getOfferedCourses());
        return student;
    }

    public static List<Student> addNewStudents() {
        Scanner scanner = new Scanner(System.in);
        List<Student> studentsList = new ArrayList<>();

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

    public static Student updateStudent(Object student) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter department name to update:");
        String name = scanner.nextLine();

        Student existingDept = findStudentByName(name);
        if (findStudentByName(name).equals(null)) {
            System.out.println(Constants.DEPARTMENT_NOT_FOUND);
            return null;
        }

        System.out.println("Enter new department name:");
        String newName = scanner.nextLine();

        Student updatedStu = new Student();
        updatedStu.setId(existingStu.getId());
        updatedStu.setName(newName);
        updatedStu.setOfferedCourses(courseService.addNewCourses());

        modifyStudent(name, updatedStu);
        return updatedStu;
    }

    public static Boolean modifyStudent(String StudentName, Student updatedStudent) {
        Student existingDept = findStudentByName(StudentName);

        if (!existingDept.getId().equals(null)) {
            existingDept.setName(updatedStudent.getName());
            existingDept.registerCourse(updatedStudent.getOfferedCourses());
            System.out.println(Constants.DEPARTMENT_UPDATED_SUCCESSFULLY);
            return true;
        }

        System.out.println(Constants.DEPARTMENT_UPDATED_FAILED);
        return false;
    }

    private static Student findStudentByName(String StudentName) {

        return null;
    }

    public Student findDepartmentByName(String departmentName) {
        for (Student d : getStudent()) {
            if (d.getName().equalsIgnoreCase(departmentName)) {
                return d;
            }
        }
        System.out.println(Constants.DEPARTMENT_NOT_FOUND);
        return null;
    }

    private Student[] getStudent() {
        return null;
    }


    public static Boolean handleStudentMenu(Integer departmentOption) {


        switch (departmentOption) {
            case 1 -> {
                addNewStudents();

            }
            case 2 -> {

                Object departments = null;
                Object Student = null;
                updateStudent(Student);
            }
            case 3 -> {
            }

            case 4 -> {
                return false;
            }

        }
        return true;
    }
}
