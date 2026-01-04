/**
 * Our Java interface for managing a database of students<br>.
 */
public interface MyDatabase {


    //---------------------------------------
    //	getNumStudents
    //---------------------------------------
    /**
     * This method returns the number of students in the database.<br>
     * @return The number of students in the database.
     */
    public int getNumStudents();


    //---------------------------------------
    //	addStudent
    //---------------------------------------
    /**
     * This method adds a new student to the database.<br>
     * - If the database does not contain any student with the same name, the Student is added to the database and the method returns true.<br>
     * - Otherwise, the Student is not added and the method returns false.<br>
     * @param _name: The name of the new Student to be added to the database.
     * @param _age: The age of the new Student to be added to the database.
     * @return Whether the student was added to the database or not.
     */
    boolean addStudent(String _name, int _age);


    //---------------------------------------
    //	removeStudent
    //---------------------------------------
    /**
     * This method removes a student from the database.<br>
     * - If the database contains a student with the requested name, the Student is removed from the database and the method returns true.<br>
     * - Otherwise, no Student is removed and the method returns false.<br>
     * @param _name: The name of the Student to be removed from the database.
     * @return Whether the student was removed from the database or not.
     */
    boolean removeStudent(String _name);


    //---------------------------------------
    //	printStudentInfo
    //---------------------------------------
    /**
     * This method prints the name and age from a student of the database.<br>
     * - If the database contains a student with the requested name, the Student's details are printed by the screen.<br>
     * - Otherwise, no Student's details are printed, just a message "Printing Error".<br>
     * @param _name: The name of the Student to be removed from the database.
     */
    void printStudentInfo(String _name);


    //---------------------------------------
    //	saveDatabaseToFile
    //---------------------------------------
    /**
     * This method saves all Student objects to the binary file passed by parameter.<br>
     * @param _fileName: The binary file the Student objects are saved to.
     */
    void saveDatabaseToFile(String _fileName);


    //---------------------------------------
    //	loadDatabaseFromFile
    //---------------------------------------
    /**
     * This method reads the Student objects from the binary file passed by parameter.<br>
     * @param _fileName: The binary file the Student objects are read from.
     */
    void loadDatabaseFromFile(String _fileName);

}
