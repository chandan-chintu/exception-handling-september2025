package withexceptionhandling;

public class ThrowExample {
    public static void main(String[] args) {
        try{
            int a= 20;
            if(a==10){
                System.out.println("a is : "+a);
            }
            // added dummy lines
            //new code

            if(a==20){
                throw new RuntimeException("a is 20 hence throwing exception!");
            }
        } catch (RuntimeException e){
            System.out.println("exception occurred :"+e.getMessage()+"---"+e.getClass());
        }
        // added dummy lines

    }
}
