package com.dsa.leetcode.blind75;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
	
	    public static int longestConsecutiveBruteforce(int[] nums) {
	        int longestStreak = 0;

	        for (int num : nums) {
	            int currentNum = num;
	            int currentStreak = 1;

	            // Keep checking if the next consecutive number exists in the array
	            while (arrayContains(nums, currentNum + 1)) {
	                currentNum += 1;
	                currentStreak += 1;
	            }

	            longestStreak = Math.max(longestStreak, currentStreak);
	        }

	        return longestStreak;
	    }

	    private static boolean arrayContains(int[] arr, int target) {
	        for (int num : arr) {
	            if (num == target) {
	                return true;
	            }
	        }
	        return false;
	    }
	    
	    public static int longestConsecutive(int[] nums) {
	        if (nums == null || nums.length == 0) {
	            return 0;
	        }

	        Set<Integer> numSet = new HashSet<>();
	        for (int num : nums) {
	            numSet.add(num);
	        }

	        int longestStreak = 0;

	        for (int num : numSet) {
	            // Only start counting if 'num' is the beginning of a sequence
	            if (!numSet.contains(num - 1)) {
	                int currentNum = num;
	                int currentStreak = 1;

	                while (numSet.contains(currentNum + 1)) {
	                    currentNum += 1;
	                    currentStreak += 1;
	                }

	                longestStreak = Math.max(longestStreak, currentStreak);
	            }
	        }

	        return longestStreak;
	    }
	
	public static void main(String[] args) {
		int[] nums = {100, 4, 200, 1, 3, 2};
        System.out.println("Output Bruteforce: " + longestConsecutiveBruteforce(nums)); // Expected: 4 ([1, 2, 3, 4])

        System.out.println("Output Optimal : " + longestConsecutive(nums)); // Expected: 4 ([1, 2, 3, 4])

	}
	
	/*
	 *Time Complexity: O(N³) — The outer loop runs N times, the while loop can run up to N times, 
	 *and arrayContains scans N elements each time. (Will result in Time Limit Exceeded on LeetCode).
      Space Complexity: O(1) — No extra data structures used.

       Time Complexity: O(N) — Adding elements to the HashSet takes O(N). Although there is a while loop inside the for loop, 
       each element is visited at most twice (once in the outer loop, 
       and at most once in the while loop when it's part of a valid sequence).
       Space Complexity: O(N) — To store the elements in the HashSet.
	 */

}
