import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Employee {
    String name;
    String gender;
    double experience;
    double salary;
    String dept;

    Employee(String name,String gender,double experience,double salary,String dept)
    {
        this.name=name;
        this.gender=gender;
        this.experience=experience;
        this.salary=salary;
        this.dept=dept;
    }
    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", experience=" + experience +
                ", salary=" + salary +
                '}';
    }
}
class Mainclass2
{
    public static void main(String[]args){
        List<Employee> ls= Arrays.asList(new Employee("Nandhini","female",8,20000,"IT"),
               new Employee("Kavin","female",6,50000,"IT"),new Employee("Aju","male",5,6000,"NonIT"));
        ls.stream().filter(s->s.gender.equals("female") && s.experience>=5).map(s->s.name).forEach(System.out::println);
        ls.stream().filter(s->s.name.startsWith("A")).map(s->s.name).forEach(System.out::println);
        ls.stream().filter(s->s.dept.equals("IT")).map(s->s.name).forEach(System.out::println);


    }
}
