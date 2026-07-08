public class WrapperClass {
    public static void main(String[]args) {
        int n=100;
        Integer i=Integer.valueof(n);
        i=200;
        int a=i.intvalue();
        int b=i;
    }
}