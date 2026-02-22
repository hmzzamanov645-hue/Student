//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      Student student=new Student(1,"Hamza",Grade.A);
      Student student1=new Student(1,"Elmar",Grade.C);
      Student student2=new Student(3,"Xazar",Grade.F);

        System.out.println(student1.equals(student));
        System.out.println(student2.equals(student1));
        System.out.println(student.equals(student2));
    }
}