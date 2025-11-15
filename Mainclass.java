import java.util.ArrayList;
import java.util.List;

class Student {
    String name;
    int grade;

    Student(String name,int grade) {
        this.name=name;
        this.grade=grade;
    }
    @Override
    public String toString(){
        return name +" - "+grade;
    }
}
public class Mainclass {
    public static void main(String[]args) {
        List<Student> ls=new ArrayList<>();
        ls.add(new Student("Nandhini",60));
        ls.add(new Student("Kavin",80));
        ls.add(new Student("Priya",30));
        ls.stream().filter(s->s.grade>50).forEach(System.out::println);
    }
}

