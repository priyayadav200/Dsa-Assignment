import java.util.HashSet;

public class TwoSum {

    public static boolean hasPairWithSum(int[] arr, int target) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            int needed = target - num;

            if (set.contains(needed)) {
                return true;
            }
            set.add(num);
        }

        return false;
    }

    
    public static void main(String[] args) {

        int[] arr1 = {0, -1, 2, -3, 1};
        int target1 = -2;

        int[] arr2 = {1, -2, 1, 0, 5};
        int target2 = 0;

        int[] arr3 = {11};
        int target3 = 11;

        System.out.println(hasPairWithSum(arr1, target1)); // true
        System.out.println(hasPairWithSum(arr2, target2)); // false
        System.out.println(hasPairWithSum(arr3, target3)); // false
    }
}

