import java.io.*;
class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private int studentID;
    private String name;
    private String grade;

    // Constructor
    public Student(int studentID, String name, String grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }

    // Method to display student details
    public void display() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
    }
}

public class Main {
    public static void main(String[] args) {
        // Create a Student object
        Student student = new Student(101, "Alice Johnson", "A");

        // File to store serialized object
        String filename = "student.ser";

        // --- Serialization ---
        try (FileOutputStream fos = new FileOutputStream(filename);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(student);
            System.out.println("Student object serialized successfully.");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // --- Deserialization ---
        try (FileInputStream fis = new FileInputStream(filename);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            Student deserializedStudent = (Student) ois.readObject();
            System.out.println("\nDeserialized Student object:");
            deserializedStudent.display();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
