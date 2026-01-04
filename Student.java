//---------------------------------------
//	IMPORTS
//---------------------------------------
import java.io.Serializable;

//---------------------------------------
//	CLASS
//---------------------------------------
/**
 * Our Java class representing a Student<br>.
 */
public class Student implements Serializable {

    //---------------------------------------
    //	Fields
    //---------------------------------------
    /**
     * The field name stores the name of the Student.
     */
    private String name;

    /**
     * The field age stores the age of the Student.
     */
    private int age;

    //---------------------------------------
    //	Constructor
    //---------------------------------------
    /**
     * The constructor uses the fields to create a new Student.<br>
     * @param _name: The name of the student.
     * @param _age: The age of the student.
     */
    public Student(String _name, int _age) {
        this.name = _name;
        this.age = _age;
    }


    //---------------------------------------
    //	Get Methods
    //---------------------------------------
    /**
     * Given a concrete Student (this), the function returns its name.<br>
     * @return The name of the student.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Given a concrete Student (this), the function returns its age.<br>
     * @return The age of the student.
     */
    public int getAge() {
        return this.age;
    }


    //---------------------------------------
    //	Set Methods
    //---------------------------------------
    /**
     * Given a concrete Student (this), the function modifies its name.<br>
     * @param _name - The new name of the Student.
     */
    private void setName(String _name) {
        this.name = _name;
    }

    /**
     * Given a concrete Student (this), the function modifies its age.<br>
     * @param _age - The new age of the Student.
     */
    private void setAge(int _age) {
        this.age = _age;
    }

}
