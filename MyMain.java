/**
 * Our main class for understanding abstraction via interfaces.<br>
 */
public class MyMain {

    //--------------------------------------------------
    //	testAbstraction
    //--------------------------------------------------
    /**
     * This function tests the Student Database functionality.<br>
     */
    public static void testMyDatabase(){
        System.out.println("\nTesting MyDatabase functionality\n");

        // 1. We create a MyDatabaseImplementation object.
        MyDatabase d = new MyDatabaseImplementation();

        // 2. We read the content from a file.
        d.loadDatabaseFromFile("myStudents.ser");

        // 3. We iterate through the students
        int i = d.getNumStudents();
        System.out.println(i);

        // 4. We create three new students.
        boolean b = d.addStudent("Helen Mirren", 20);
        System.out.println(b);
        b = d.addStudent("Mary McDonnell", 21);
        System.out.println(b);
        b = d.addStudent("Jack Nicholson", 22);
        System.out.println(b);

        // 5. We check the number of students.
        i = d.getNumStudents();
        System.out.println(i);

        // 6. We try to create a student with the same name as one of the existing students.
        b = d.addStudent("Mary McDonnell", 23);
        System.out.println(b);
        i = d.getNumStudents();
        System.out.println(i);

        // 7. We print the info of the 1 of the students we have created.
        d.printStudentInfo("Mary McDonnell");

        // 8. We remove the student with the name "Mary".
        b = d.removeStudent("Mary McDonnell");
        System.out.println(b);
        i = d.getNumStudents();
        System.out.println(i);

        // 9. We print the info of the 1 of the students we have created.
        d.printStudentInfo("Mary McDonnell");

        // 10. We try to remove Mary again
        b = d.removeStudent("Mary McDonnell");
        System.out.println(b);

        i = d.getNumStudents();
        System.out.println(i);

        // 11. We save the database to a file.
        d.saveDatabaseToFile("myStudents.ser");
    }


    //--------------------------------------------------
    //	MAIN
    //--------------------------------------------------
    /**
     * Main Method.<br>
     * @param args - We will run the program parameter free, so do not worry about it.
     */
    public static void main(String[] args) {
        // 1. We parse any parameter in
        ;

        // 2. We call to the method we want to try
        testMyDatabase();
    }

}