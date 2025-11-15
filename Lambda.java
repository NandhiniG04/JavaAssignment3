import java.util.Arrays;
import java.util.List;

interface Hello
{
    void hello();
    static void hi()
    {
        System.out.println("Hello from default method...");
    }
}

class LambdaImpl implements Hello
{
    @Override
    public void hello()
    {
        System.out.println("Hello from Hello interface...");
    }
}
public class Lambda {
    public static void main (String[]args)
    {
//        List<Integer> list= Arrays.asList(1,2,3,4,5);
//        list.forEach((num)->
//        {
//            if(num%2==0)
//                System.out.println(num);
//        });
//        Hello hello=()->{
//            System.out.println("Hellofrom Lamda Expression...");
//        };
//        hello.hello();
//
//            Hello h1=new LambdaImpl();
//            h1.hello();
        List<String> lf=Arrays.asList("Apple","Banana","Orange");
        lf.forEach(System.out::println);


    }
}
