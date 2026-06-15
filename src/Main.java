import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your choice:");

        Student s1 = new Student(512, "Ashlesha", 85.06);
        Student s2 = new Student(513, "Priya", 95.99);
        Student s3 = new Student(514,"Asha",74.86);
        Student s4 = new Student(515,"Shruti",91.33);

        manager.addStudent(s1);
        manager.addStudent(s2);
        manager.addStudent(s3);
        manager.addStudent(s4);

        int choice;

        do{
            System.out.println("===== Student Management System =====");
            System.out.println("1. Add Students");
            System.out.println("2. Display Students");
            System.out.println("3. Search Students");
            System.out.println("4. Find Topper Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort By Marks");
            System.out.println("7. Exit");

            System.out.println("Enter Your Choice:" );
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Enter Id: ");
                int id = sc.nextInt();

                sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();

                manager.addStudent(new Student(id, name, marks));
                System.out.println("Student added successfully!");

            }
            else if (choice == 2) {
                manager.displayStudents();

            }
            else if (choice == 3) {

                System.out.print("Enter ID to search: ");
                int id = sc.nextInt();
                manager.searchStudent(id);

            }
            else if (choice == 4) {
                manager.findTopper();

            }
            else if (choice == 5) {

                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();
                manager.deleteStudent(id);

            }
            else if (choice == 6) {
                manager.sortByMarks();
                manager.displayStudents();

            }
            else if (choice == 7) {
                System.out.println("Exiting program...");

            }
            else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}




