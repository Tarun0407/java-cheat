import java.util.Scanner;

class Student {
    String USN;
    String Name;
    String Branch;
    String Phone;

    Student(String USN, String Name, String Branch, String Phone) {
        this.USN = USN;
        this.Name = Name;
        this.Branch = Branch;
        this.Phone = Phone;
    }

    void display() {
        System.out.println("USN : " + USN);
        System.out.println("Name : " + Name);
        System.out.println("Branch : " + Branch);
        System.out.println("Phone : " + Phone);
        System.out.println("....................");
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int N = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[N];

        for (int i = 0; i < N; i++) {
            System.out.println("\nEnter details of Student " + (i + 1));
            System.out.print("Enter USN: ");
            String usn = sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Branch: ");
            String branch = sc.nextLine();
            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            students[i] = new Student(usn, name, branch, phone);
        }

        System.out.println("\n---------- Student Details ----------");
        for (int i = 0; i < N; i++) {
            System.out.println("\nStudent " + (i + 1));
            students[i].display();
        }

        sc.close();
    }
}
