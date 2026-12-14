/*
Given an array nums of size n, return the majority element.
The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.
Example 1:
Input: nums = [3,2,3]
Output: 3
*/
class Solution {
    public int majorityElement(int[] nums) {
        int co = 0 ;
        int cand = 0;
        for(int i = 0 ;  i<nums.length ; i++){
            if(co == 0){
                cand = nums[i];
            }
            if(cand == nums[i]){
                co++;
            }
            else{
                co--;
            }
        }
        return cand;
    }
}
