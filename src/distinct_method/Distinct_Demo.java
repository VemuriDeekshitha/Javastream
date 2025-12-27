package distinct_method;

import java.util.*;

class Student{
	int id;
	String name;
	int marks;
	Student(int id,String name,int marks){
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	@Override
	public boolean equals(Object o) {
		if(o==null)return false;
		if(this==o) return true;
		if(!(o instanceof Student))return true;
		Student s=(Student) o;
		return this.id==s.id &&this.name.equals(s.name)&&this.marks==s.marks;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id,name,marks);
	}
}
public class Distinct_Demo {
	public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(1, "A", 90));
        students.add(new Student(2, "B", 80));
        students.add(new Student(1, "A", 90)); 
        students.add(new Student(3, "C", 70));
        students.add(new Student(2, "B", 80)); 

    }
	
	

}
