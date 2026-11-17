class Solution {
    public int trap(int[] height) {
        if(height.length == 0) return 0;

        int leftMax = height[0];
        int rightMax = height[height.length - 1];
        int totalWater = 0;

        int left = 0;
        int right = height.length - 1;
        while(left < right) {
            if(leftMax < rightMax) {
                left++;
                leftMax = Math.max(leftMax, height[left]);
                totalWater += leftMax - height[left];
            } else {
                right--;
                rightMax = Math.max(rightMax, height[right]);
                totalWater += rightMax - height[right];
            }
        }
        return totalWater;
        
    }
}
