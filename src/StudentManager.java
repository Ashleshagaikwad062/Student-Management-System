public class StudentManager {
    Student[] students = new Student[100];
    int count = 0;

    public void addStudent(Student s) {
        students[count] = s;
        count++;
    }


    public void displayStudents() {

        if (count == 0) {
            System.out.println("No students found!");
            return;
        }

        for (int i = 0; i < count; i++) {
            students[i].displayStudent();
            System.out.println();
        }
    }

    public void searchStudent(int targetId) {

        for (int i = 0; i < count; i++) {
            if (students[i].id == targetId) {
                System.out.println("Student Found!");
                students[i].displayStudent();
                return;
            }
        }
        System.out.println("Student Not Found!");
    }

    public void findTopper() {
        if (count == 0) {
            System.out.println("No students found!");
            return;
        }
        int topperIndex = 0;

        for (int i = 0; i < count; i++) {
            if (students[i].marks > students[topperIndex].marks) {
                topperIndex = i;
            }
        }
        System.out.println("Topper");
        students[topperIndex].displayStudent();
    }

    public void deleteStudent(int targetId) {

        if (count == 0) {
            // System.out.println("Deleted Student!");
            System.out.println("No students found!");
            return;
        }
        int index = -1;

        for (int i = 0; i < count; i++) {
            if (students[i].id == targetId) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Student Not Found!");
            return;
        }
        for (int j = index; j < count - 1; j++) {
            students[j] = students[j + 1];
        }
        count--;
        System.out.println("Student Deleted Successfully!");
    }

    public void sortByMarks() {
        if (count == 0) {
            System.out.println("No Students Found!");
            return;
        }
        for (int i = 0; i < count; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < count; j++) {

                if (students[j].marks > students[maxIndex].marks) {
                    maxIndex = j;
                }
            }
            Student temp = students[i];
            students[i] = students[maxIndex];
            students[maxIndex] = temp;
        }
        System.out.println("Students sorted by marks!");
    }
}


