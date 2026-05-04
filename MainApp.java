package ObjectOrientedProgramming.OOPDemo;

import ObjectOrientedProgramming.OOPDemo.Menu.Menu;
import ObjectOrientedProgramming.OOPDemo.Services.*;
import ObjectOrientedProgramming.OOPDemo.Utils.MenuMessages;

import java.util.Scanner;

import static ObjectOrientedProgramming.OOPDemo.Services.TeacherService.courseService;


public class MainApp {


    static Menu menu = new Menu();
    static Scanner input = new Scanner(System.in);
    private static StudentService studentService;

    public static void main(String[] args) {
        UniversityService universityService = new UniversityService();

        Boolean mainMenuContinue = true;
        while (mainMenuContinue) {
            menu.displayMenu();
            Integer option = input.nextInt();
            switch (option) {
                case 1 -> {
                    Boolean uniMenuContinue = true;
                    while (uniMenuContinue) {
                        System.out.println(" *********** University Menu ***********");
                        System.out.println(MenuMessages.UNIVERSITY_MENU_MESSAGE);
                        Integer universityOption = input.nextInt();
                        uniMenuContinue = universityService.handleUniversityMenu(universityOption);
                    }
                }
                case 2 -> {
                    Boolean departmentMenuContinue = true;
                    while (departmentMenuContinue) {
                        System.out.println(" *********** Department Menu ***********");
                        System.out.println(MenuMessages.DEPARTMENT_MENU_MESSAGE);
                        Integer departmentOption = input.nextInt();

                        departmentMenuContinue = DepartmentService.handleDepartmentMenu((departmentOption));
                    }
                }
                case 3 -> {
                    System.out.println("Teacher Menu");
                    {

                        Boolean teachermenuContinu = true;
                        while (teachermenuContinu) {
                            System.out.println(" *********** Teacher Menu ***********");
                            System.out.println(MenuMessages.TEACHER_MENU_MESSAGE);
                            Integer teacherOption = input.nextInt();
                            teachermenuContinu = TeacherService.handleTeacherMenu(teacherOption);
                        }
                    }
                }


                case 4 ->{
                    System.out.println("Student Menu");
                
                    Boolean Continue = true;
                    while(Continue){
                        System.out.println(" *********** Student Menu ***********");
                        System.out.println(MenuMessages.STUDENT_MENU_MESSAGE);
                        Integer studentOption =input.nextInt();
                        Continue = studentService.handleStudentMenu(studentOption);
                    }
                }


                case 5 ->  {
                    Boolean Continue = true;
                    while(Continue){
                        System.out.println(" *********** Course Menu ***********");
                        System.out.println(MenuMessages.COURSE_MENU_MESSAGE);
                        Integer CourseOption =input.nextInt();
                        CourseService courseService = null;
                        Continue = courseService.handleCourseMenu(CourseOption);
                    }}

                case 6 -> {
                    System.out.println("Exit");
                    mainMenuContinue = false;
                }
            }
        }
    }
}






