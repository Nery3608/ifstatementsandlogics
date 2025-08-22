import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Your Age: ");
        int age = input.nextInt();

        System.out.print("Your G.P.A.: ");
        double gpa = input.nextDouble();

        System.out.println("Credits Completed: ");
        int credits = input.nextInt();

        System.out.println("Is student a resident? ");
        boolean resident = input.nextBoolean();

        System.out.println("Does student get financial aid? ");
        boolean financialAid = input.nextBoolean();

        System.out.println("=== STUDENT REPORT ===");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println("Credits Completed: " + credits);

        if (resident) {
            System.out.println("Student resident is a resident");
        } else {
            System.out.println("Student is not a resident");
        }

        if  (financialAid) {
            System.out.println("Student has a financial Aid");
        } else {
            System.out.println("Student does not have financial Aid");
        }



        System.out.println();

        int standing = 0;
        if (gpa >= 3.5) {
            standing = 4;
        } else if (gpa >= 2.0) {
            standing = 3;
        } else if (gpa >= 1.5){
            standing = 2;
        }else{
            standing = 1;
        }


        if (standing == 4) {
            System.out.println("Academic Standing: Dean's List");
        } else if (standing == 3) {
            System.out.println("Academic Standing: Good Standing");
        } else if (standing == 2) {
            System.out.println("Academic Warning");
        } else {
            System.out.println("Academic Probation");
        }



        int grade = 0;
        if (credits >= 90) {
            grade = 12;
        } else if (credits >= 60) {
            grade = 11;
        } else if (credits >= 30){
            grade = 10;
        } else {
            grade = 9;
        }

        if (grade == 12) {
            System.out.println("Class Level: Senior");
        } else if (grade == 11) {
            System.out.println("Class Level: Junior");
        } else if (grade == 10) {
            System.out.println("Class Level: Sophomore");
        } else {
            System.out.println("Class Level: Freshman");
        }



        System.out.println();

        System.out.println("=== ELIGIBILITY STATUS ===");
        if (standing == 4 && grade >= 11) {
            System.out.println("Honor Society: Eligible");
        } else {
            System.out.println("Honor Society: Not Eligible");
        }

        if (credits >= 120 && gpa > 2.0) {
            System.out.println("Graduation: Eligible");
        } else {
            System.out.println("Graduation: Not Eligible (needs 120 more credits)");
        }

        if (credits >= 3.0 && gpa > 2.5) {
            System.out.println("Scholarship: Eligible");
        }

    }





}
