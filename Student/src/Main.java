import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StudentManager manage = new StudentManager();
        manage.setStudent("Monesh","Computer Science");
        manage.setStudent("Ali","Computer Science");
        manage.setStudent("Ajay","Computer Science");
        manage.setStudent("Monesh","Electronics and Communication");
        manage.setStudent("Ali","Electronics and Communication");

        Student stu = manage.getStudentById(2);
        System.out.println(stu.getName()+" "+stu.getCourse());

        ArrayList<Student> courseStudent = manage.getStudentByCourseName("Civil");
        for(Student stud: courseStudent){
            System.out.println(+stud.getId()+" "+stud.getName()+" "+ stud.getCourse());
        }
        if(courseStudent.size() == 0){
            System.out.println("No Students found in that course");
        }

    }
}

class Student{
    private int id;
    private String name;
    private String course;
    private double marks;

    public Student(int id, String name, String course){
        this.id = id;
        this.name = name;
        this.course = course;
    }
    public void setMarks(double marks){
        this.marks = marks;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getCourse(){
        return course;
    }
}
class StudentManager{
    private static int id = 1;
    private static ArrayList<Student> list = new ArrayList<>();

    public void setStudent(String name,String course){
        Student student = new Student(id,name,course);
        list.add(student);
        id++;
    }
    public Student getStudentById(int id){
        for(Student stu: list){
            int identity = stu.getId();
            if(identity == id){
                return stu;
            }
        }
        return null;
    }

    public ArrayList<Student> getStudentByCourseName(String course){
        ArrayList<Student> courseStudents = new ArrayList<>();
        for(Student stu : list){
            if(stu.getCourse().equals(course)){
                courseStudents.add(stu);
            }
        }
        if(courseStudents.size() > 0){
            return  courseStudents;
        }
        return courseStudents;
    }

    public void setMarks(int id,double marks){
        Student stud = getStudentById(id);
        stud.setMarks(marks);
    }
}
