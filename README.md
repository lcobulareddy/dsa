
#  Second Largest Number in Java

This repository contains a simple and efficient Java program to find the second largest unique number in an array using O(n) time.
##  Features
- Beginner-friendly Java code  
- Handles duplicate values  
- No sorting required  
- One-pass solution (O(n) time)
  
##  Approach
We maintain two variables:

- largest
- secondLargest

For each element:
1. If the element is greater than largest, update both variables.
2. Else if it is less than largest but greater than secondLargest, update secondLargest.

###  Time Complexity  
O(n) — one scan through the array

###  Space Complexity  
O(1) — constant space



##  Java Code

`java
public class SecondLargest {
    public static Integer secondLargest(int[] arr) {
        if (arr == null || arr.length < 2) return null;

        Integer largest = null;
        Integer second = null;

        for (int x : arr) {
            if (largest == null || x > largest) {
                if (largest != null && x != largest) {
                    second = largest;
                }
                largest = x;
            } else if (x != largest && (second == null || x > second)) {
                second = x;
            }
        }

        return second;
    }

    public static void main(String[] args) {
        int[] arr = {5, 3, 9, 9, 1};
        Integer result = secondLargest(arr);

        System.out.println(result == null ? "No second largest number" : result);
    }
}
