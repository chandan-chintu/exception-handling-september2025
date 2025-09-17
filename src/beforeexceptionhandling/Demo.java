package beforeexceptionhandling;

public class Demo {
    public static void main(String[] args) {

        // example for exception not handled scenario

        int a=10;
        int b=0;
        int res=0;

      //  res=a/b;

        System.out.println("a is : "+a);
        System.out.println("b is : "+b);
        System.out.println("res is : "+res);
        res=a/b;
        System.out.println("after");
    }
}