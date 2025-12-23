import java.util.Arrays;

public class twoSum {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,9,12};
        int target = 15;
        int[] ans = twoSum(arr,target);
        System.out.println(Arrays.toString(ans));
    }
    static int[] twoSum(int[] arr,int target){
        int[] ans = new int[2];
        int i = 0;
        int j = arr.length - 1;
        while(i<j){
//            int sum = arr[i]+arr[j];
            if(arr[i]+arr[j] == target){
                return new int[]{i,j};
            }else if(arr[i]+arr[j] > target){
                j--;
            }else{
                i++;
            }
        }
        return null;
    }
}
