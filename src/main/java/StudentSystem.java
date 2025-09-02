import java.sql.*;
import java.util.*;

class StudentRecordSystem {
    static Connection con;

    public static void connectDB() throws Exception {
        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db", "root", "root");
    }

    public static void addStudent(int id,String name,int age, String course, int marks, String contact) throws Exception {
        PreparedStatement pstmt = con.prepareStatement(
                "INSERT INTO students(id, name, age, course, marks, contact) VALUES(?, ?, ?, ?, ?, ?)");
        pstmt.setInt(1,id);
        pstmt.setString(2, name);
        pstmt.setInt(3,age);
        pstmt.setString(4, course);
        pstmt.setInt(5, marks);
        pstmt.setString(6,contact);
        pstmt.executeUpdate();
        System.out.println("Student added successfully!");
    }

    public static void viewStudents() throws Exception {
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM students");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getString("age")+" "+
                    rs.getString("course") + " " +
                    rs.getInt("marks") +" "+
                            rs.getString("contact"));
        }
    }

    public static void updateMarks(int id, int marks) throws Exception {
        PreparedStatement pstmt = con.prepareStatement(
                "UPDATE students SET marks=? WHERE id=?");
        pstmt.setInt(1, marks);
        pstmt.setInt(2, id);
        pstmt.executeUpdate();
        System.out.println("Marks updated successfully!");
    }

    public static void deleteStudent(int id) throws Exception {
        PreparedStatement pstmt = con.prepareStatement(
                "DELETE FROM students WHERE id=?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate();
        System.out.println("Student deleted successfully!");
    }

    public static void main(String[] args) throws Exception {
        connectDB();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Add Student\n2. View Students\n3. Update Marks\n4. Delete Student\n5. Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("enter ID: ");
                    int id=sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("enter age: ");
                    int age= sc.nextInt();
                    System.out.print("Enter Course: ");
                    String course = sc.next();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    System.out.print("enter contact: ");
                    String contact=sc.next();
                    addStudent(id,name,age,course,marks,contact);
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    System.out.print("Enter New Marks: ");
                    marks = sc.nextInt();
                    updateMarks(id,marks);
                    break;
                case 4:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    deleteStudent(id);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    con.close();
                    return;
            }
        }
    }
}

