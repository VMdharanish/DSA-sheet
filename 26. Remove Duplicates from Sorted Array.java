/*
You are given an integer array nums sorted in non-decreasing order. Let k be the number of distinct elements in nums.
Your task is to:
Modify nums in-place so that its first k elements contain each distinct value exactly once, in sorted order.
Return k.
Only the first k elements of nums are checked. The remaining elements can have any value, and you do not need to change the length of the array.
Example 1:
Input: nums = [1,1,2]
Output: 2, nums = [1,2,_]
Explanation: Your function should return k = 2, with the first two elements of nums being 1 and 2 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).
  */
class Solution {
    public int removeDuplicates(int[] nums) {
        int i = 1;
        int len = nums.length;
        for(int j = 1 ; j < len ; j++){
            if(nums[j] != nums[i-1]){
                nums[i] = nums[j];
                i++;
            }
        }
        return i;
    }
}
