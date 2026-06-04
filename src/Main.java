import firstquestion.Container;

public class Main {

    public static void main(String[] args) {

        // Store Student Name
        Container<String> studentName = new Container<>();
        studentName.save("Clementine Iradukunda");

        // Store Student Age
        Container<Integer> studentAge = new Container<>();
        studentAge.save(23);

        // Store Student GPA
        Container<Double> studentGPA = new Container<>();
        studentGPA.save(3.8);

        // Display Results
        System.out.println("Student Name: " + studentName.retrieve());
        System.out.println("Student Age: " + studentAge.retrieve());
        System.out.println("Student GPA: " + studentGPA.retrieve());
    }
}