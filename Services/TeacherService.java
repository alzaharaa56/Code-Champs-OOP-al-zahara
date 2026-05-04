package ObjectOrientedProgramming.OOPDemo.Services;

import ObjectOrientedProgramming.OOPDemo.Entities.Course;
import ObjectOrientedProgramming.OOPDemo.Entities.Student;
import ObjectOrientedProgramming.OOPDemo.Entities.Teacher;
import ObjectOrientedProgramming.OOPDemo.Utils.Constants;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TeacherService {

    static Integer counter = 1;
    static PersonService personService = new PersonService();
    static DepartmentService departmentService = new DepartmentService();
    public static CourseService courseService = new CourseService();
    private static Scanner scanner;
    private static Student student;

    public static Teacher addNewTeacher() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("** Adding new teacher **");

        Teacher teacher = (Teacher) personService.addNewPerson(student);
        /*teacher.setId(UUID.randomUUID());

        System.out.println("Enter Name");
        String teacherName = scanner.nextLine();
        teacher.setName(teacherName);

        System.out.println("Enter Email");
        String teacherEmail = scanner.nextLine();
        teacher.setEmail(teacherEmail);

        System.out.println("Enter Phone Number");*/

        teacher.setTeacherId("TH-" + counter);
        counter += 1;

        System.out.println("Departments & Associated Courses: ");
        UniversityService.university.displayDepartments();

        teacher.setDepartment(departmentService.addNewDepartment());

        teacher.setCourseList(courseService.addNewCourses());

        return teacher;
    }

    public static List<Teacher> addNewTeachers() {
        Scanner scanner = new Scanner(System.in);
        List<Teacher> teacherList = new ArrayList<>();
        Boolean continueFlag = true;
        while (continueFlag) {
            teacherList.add(addNewTeacher());
            System.out.println(Constants.INPUT_EXIT_CONTINUE_MESSAGE_TEACHER);
            if (scanner.nextLine().equalsIgnoreCase("q")) {
                continueFlag = false;
            }
        }
        return teacherList;
    }

    public static Teacher updateTeacher() {

        System.out.println("Enter teacher ID to update:");
        String id = scanner.nextLine();

        Teacher existingTeacher = findTeacherById(id);

        if (existingTeacher == null) {
            System.out.println(Constants.TEACHER_UPDATED_FAILED);
            return null;
        }

        System.out.println("Enter new Email:");
        String email = scanner.nextLine();

        System.out.println("Enter new Phone Number:");
        String phone = scanner.nextLine();

        System.out.println("Enter new Courses:");
        List<Course> newCourses = courseService.addNewCourses();

        existingTeacher.setEmail(email);
        existingTeacher.setPhoneNumber(phone);
        existingTeacher.setCourseList(newCourses);

        System.out.println(Constants.TEACHER_UPDATED_SUCCESSFULLY);

        return existingTeacher;
    }


    public Boolean modifyTeacher(String teacherId, Teacher updatedTeacher) {
        Teacher existingTeacher = findTeacherById(teacherId);

        if (!existingTeacher.getId().equals(null)) {
            existingTeacher.setCourseList(updatedTeacher.getCourseList());
            existingTeacher.setEmail(updatedTeacher.getEmail());
            existingTeacher.setPhoneNumber(updatedTeacher.getPhoneNumber());
            System.out.println(Constants.TEACHER_UPDATED_SUCCESSFULLY);
            return true;

        }

        System.out.println(Constants.TEACHER_UPDATED_FAILED);
        return false;
    }


    public static Teacher findTeacherById(String teacherId) {
        for(Teacher t : getTeacher()){
            if(t.getTeacherId().equalsIgnoreCase(teacherId)){
                return t;
            }
        }
        return null;
    }

    private static Teacher[] getTeacher() {
        return null;
    }

    public static void displayTeachers() {

        for (Teacher t : getTeacher()) {

            System.out.println("Teacher ID: "+ t.getTeacherId());
            personService.displayPerson(t);
        }
    }
    public static void displayTeachersByName(String name) {

        for (Teacher t : getTeacher()) {
            if(t.getName().equalsIgnoreCase(name)){
                System.out.println("Teacher ID: "+ t.getTeacherId());
                personService.displayPerson(t);}else{
                System.out.println(Constants.TEACHER_NOT_FOUND);

            }
        }
    }
    public static Teacher[] removeTeacher(){
        System.out.println("Enter Teacher ID to Remove: ");
        Teacher teacherToRemove = findTeacherById(scanner.nextLine());
        Teacher[] status = getTeacher().clone();
        System.out.println(status.equals(true)){


            String teacherDeletedSuccessfully2 = Constants.TEACHER_DELETED_SUCCESSFULLY;
            (Constants.TEACHER_DELETED_SUCCESSFULLY :Constants.TEACHER_DELETED_SUCCESSFULLY));}
        return status;


    }

    public static Boolean handleTeacherMenu(Integer teacherOption) {


        switch (teacherOption) {
            case 1 -> {
                UniversityService.university.setTeacherList(addNewTeachers());
            }
            case 2 -> {
                updateTeacher();
            }
            case 3 -> {
                removeTeacher();
            }

            case 4 -> {
                System.out.println(UniversityService.university.getTeacherList().size());
                System.out.println("Show Teachers");
                displayTeachers();
            }

            case 5 -> {
                System.out.println("Enter Teacher Name: ");
                displayTeachersByName(scanner.nextLine());
            }
            case 6->{
                return false;
            }
        }
        return true;
    }

}

