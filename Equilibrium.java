import javs.util.Scanner;
public class Equilibrium {
    public static void main(String[]args){
        int[] arr={1,3,2,2};
        int n=arr.lemgth;
        for(int i=0;;i++){
            int leftSum=0;rightSum=0;
            for(int j=0;j<i;j++){
                leftSum+=arr[j];
            }
            for(int j=i+1;j<n;j++){
                rightSum=arr[j];
            }
            if(leftSum==rightSum){
                System.out.println(i);
            }
            leftSum=arr[i];
        }
    }
}
