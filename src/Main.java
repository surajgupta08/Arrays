import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
       int[] arr = new int[5];
       arr[0]= 23;
       arr[1]=20;
//        System.out.print(arr[1]);
//        for (int i=0; i< arr.length;i++){
//            arr[i] = in.nextInt();
//        }
//        System.out.println(Arrays.toString(arr));
//        for(int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//        }
        String[] str = new String[5];
        for (int i=0;i< str.length;i++){
            str[i]= in.next();
        }
        System.out.println(Arrays.toString(str));

        str[1]="Suraj";
        System.out.println(Arrays.toString(str));


    }
}