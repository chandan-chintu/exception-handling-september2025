package withexceptionhandling;

public class ThrowsException {

    public static void demo() throws IllegalAccessException, InterruptedException {
       try {
           int a = 30;
           if (a == 10) {
               throw new ArithmeticException("a is and it is unchecked exception");
           }
           if (a == 20) {
               throw new IllegalAccessException("a i 20 and it is checked exception");
           }
           if (a == 30) {
               throw new InterruptedException("a is 30 and it is checked exception");
           }
           if (a == 40) {
               throw new ArrayIndexOutOfBoundsException("a is 40 and it is unchecked exception");
           }
       }catch (Exception e){
           System.out.println("Exception occurs :"+e.getMessage());
       }
    }

    public static void main(String[] args) {
        try{
            ThrowsException.demo();
        } catch (Exception e){
            System.out.println("exception occurred : "+e.getMessage()+"----"+e.getClass());
        }
    }
}
