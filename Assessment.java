interface NameToUpperCase
{
    void name(String name);
}


public class Assessment {
    public static void main (String[]args)
    {
    NameToUpperCase nm=(name)->{
        System.out.println(name.toUpperCase());
    };
    nm.name("nandhini");
    }
}

