import java.util.*;
class calculator{
    public static void main(String args[])
    {

    
    double a,b;
    System.out.println("Enter both numbers:");
    Scanner sc=new Scanner(System.in);
    a=sc.nextDouble();
    b=sc.nextDouble();
    String operator;
    System.out.println("enter the operator(+,-,*,/)");
    operator=sc.next();
    if(operator.equals("+"))
    {
        System.out.println(a+b);
    }
    else if(operator.equals("-"))
    {
        System.out.println(a - b);
    }
    else if(operator.equals("*"))
    {
        System.out.println(a*b);
    }
    else
    {
        System.out.println(a/b);
    }
    sc.close();


    }
}