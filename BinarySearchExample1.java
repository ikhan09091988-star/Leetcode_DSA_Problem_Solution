package data_structure;

public class BinarySearchExample1 {
    public static void main(String[] args) {
        int[] numbers = {2, 4, 6, 8, 10, 12, 14};
        int target = 6;

       int result= calculateBinarySearch(numbers, target);
       if(result!=-1){
           System.out.println("Element found in index="+result);
       }else{
           System.out.println("Element not found");
       }
    }

    private static int calculateBinarySearch(int[] numbers, int target) {
        int left = 0;
        int right = (numbers.length - 1);
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (numbers[mid] == target) {
                return mid;
            }
            if (numbers[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;

        }
        return -1;
    }

}
