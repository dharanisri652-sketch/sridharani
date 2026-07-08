public class ExceptionEx {
    public static void main(String[]args) {
        System.out.println("program started");
        try{
            int result=10/0;
            System.out.println(result);

        }
        catch( ArithmeticException e) {
            System.out.println("Number was Divided by zero");
        }           
        System.out.println("program Ended");
    }
}