class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] ans = new int [nums.length]; // initialised new array
        for (int i =0; i<nums.length; i++){
        ans[i] = nums[i]*nums[i];
       }
       Arrays.sort(ans);
       return ans;
    }
}