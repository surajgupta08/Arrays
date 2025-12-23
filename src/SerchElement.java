public class SerchElement {
    public static void main(String[] args) {
        int[] arr = {1,3,7,9,13};
        int target = 13;
        System.out.println(searchElementIndex(arr,target,0));
    }
    static boolean searchElement(int[] arr,int target,int index){
        if(index == arr.length){
            return false;
        }

            return (arr[index] == target)||searchElement(arr,target,index+1);
    }
    static int searchElementIndex(int[] arr,int target,int index){
        if(index == arr.length){
            return -1;
        }
        if(arr[index] == target){
            return index;
        }else{
           return searchElementIndex(arr,target,index+1);
        }


    }
}
