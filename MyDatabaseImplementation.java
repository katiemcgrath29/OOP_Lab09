//---------------------------------------
//	IMPORTS
//---------------------------------------
import java.io.*;

import java.util.ArrayList;

//---------------------------------------
//	CLASS
//---------------------------------------
public class MyDatabaseImplementation implements MyDatabase {
    private ArrayList<Student> myContent;

    public MyDatabaseImplementation() {
        this.myContent = new ArrayList<Student>();
    }

    public ArrayList<Student> getMyContent() {
        return myContent;
    }

    public int getNumStudents() {
        return myContent.size();
    }

    public boolean addStudent(String _name, int _age) {
        for(Student student : this.myContent) {
            if (student.getName().equals(_name)){
                return false;
            }
        }

        Student newStudent = new Student(_name, _age);
        this.myContent.add(newStudent);
        return true;
    }

    public boolean removeStudent(String _name){
        for (int i = 0; i<this.myContent.size(); i++){
            Student student = this.myContent.get(i);
            if (student.getName().equals(_name)){
                this.myContent.remove(i);
                return true;
            }
        }
        return false;
    }

    public void printStudentInfo(String _name){
        for (Student student : this.myContent){
            if (student.getName().equals(_name)){
                System.out.println("Name: " + student.getName() + " Age: " + student.getAge());
                return;
            }
        }
        System.out.println("Printing Errpr");
    }

    public void saveDatabaseToFile(String _fileName){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(_fileName))){
            oos.writeObject(this.myContent);
        } catch (IOException e) {
            System.out.println("Error saving database to file" + e.getMessage());
        }
    }

    public void loadDatabaseFromFile(String _fileName){
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(_fileName))){
            this.myContent = (ArrayList<Student>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + _fileName + ". Starting with empty database");
        } catch (EOFException e){
            System.out.println("End of file reached: " + _fileName + ". Starting with empty database");
            this.myContent = new ArrayList<Student>();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading database from file: " + e.getMessage());
            this.myContent = new ArrayList<Student>();
        }
    }
}
