class Solution {
    public int maxProduct(int[] nums) {

        if(nums == null || nums.length == 0){
            return 0;
        }

        int maxProduct = nums[0];
        int minProduct = nums[0];
        int globalMax = nums[0];

        for(int i=1;i<nums.length;i++){
            int current = nums[i];

            int tempMax = maxProduct;

            maxProduct = Math.max(current,Math.max(tempMax * current, minProduct * current));

            minProduct = Math.min(current,Math.min(tempMax*current,minProduct * current));

            globalMax = Math.max(globalMax,maxProduct);
        }

        return globalMax;
        
    }
}