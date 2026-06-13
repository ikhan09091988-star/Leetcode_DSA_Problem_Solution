package data_structure;

public class BinarySearchExample {

    // Binary Search Method
    public static int binarySearch(int[] arr, int target) {
        int left = 0;               // Start index
        int right = arr.length - 1; // End index

        while (left <= right) {
            int mid = left + (right - left) / 2; // Avoids overflow

            // Check if target is at mid
            if (arr[mid] == target) {
                return mid; // Found, return index
            }

            // If target is greater, ignore left half
            if (arr[mid] < target) {
                left = mid + 1;
            }
            // If target is smaller, ignore right half
            else {
                right = mid - 1;
            }
        }

        return -1; // Not found
    }

    // Main method to test
    public static void main(String[] args) {
        int[] numbers = {2, 6, 7, 10, 12, 14};
        int target = 14;

        int result = binarySearch(numbers, target);

        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found in the array.");
        }
    }
}
