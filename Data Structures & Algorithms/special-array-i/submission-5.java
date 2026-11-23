class Solution {
    public boolean isArraySpecial(int[] nums) {
        boolean isOdd = false;
        for(int i = 0; i < nums.length ; i++){
            if(nums[i] % 2 == 0){
                if(i != 0 && !isOdd){
                    return false;
                }
                isOdd = false;
            } else {
                if(i != 0 && isOdd){
                    return false;
                }
                isOdd = true;
            }
        }
        return true;
    }
}