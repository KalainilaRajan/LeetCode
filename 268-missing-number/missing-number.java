class Solution {
    public int missingNumber(int[] nums) {
        int sum =0;
        for(int i =0;i<=nums.length;i++){
            sum=sum+i;
        }
        int s=0;
        for(int i=0;i<nums.length;i++){
            s=s+nums[i];

        }

        return sum-s;
    }
}