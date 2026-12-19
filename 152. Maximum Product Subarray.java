/*
Given an integer array nums, find a subarray that has the largest product, and return the product.

The test cases are generated so that the answer will fit in a 32-bit integer.

Note that the product of an array with a single element is the value of that element.
​​​​​​​Example 1:
Input:
 nums = [2,3,-2,4]
Output: 6
Explanation: [2,3] has the largest product 6.
Example 2:
Input: nums = [-2,0,-1]
Output: 0
Explanation: The result cannot be 2, because [-2,-1] is not a subarray.
*/
class Solution {
    public int maxProduct(int[] nums) {
        int rtol = 1;
        int ltor = 1;
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        for(int i = 0 ; i< n; i++){
            if(ltor == 0){
                ltor = 1;
            }
            if(rtol == 0){
                rtol = 1;
            }
            ltor *= nums[i];
            int j = n-i-1;
            rtol *= nums[j];
            max = Math.max(ltor,Math.max(rtol,max));
        }
        return max;
    }
}
