import java.util.*;

public class SecondLargestUnique {
    public static int findSecondLargestUnique(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        List<Integer> unique = new ArrayList<>();
        for (int num : freq.keySet()) {
            if (freq.get(num) == 1) {
                unique.add(num);
            }
        }
        if (unique.size() < 2) {
            return -1;
        }

        
        Collections.sort(unique, Collections.reverseOrder());
        return unique.get(1);
    }

    public static void main(String[] args) {
        int[] input1 = {3, 5, 2, 5, 6, 6, 1};
        System.out.println(findSecondLargestUnique(input1)); 

        int[] input2 = {7, 7, 7};
        System.out.println(findSecondLargestUnique(input2)); 
    }
}