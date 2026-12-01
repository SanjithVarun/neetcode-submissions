class Solution {
    public boolean hasDuplicate(int[] nums) {
       boolean foundDuplicate = false;
        for(int startIndex = 0; startIndex < nums.length; startIndex++){
            for(int j = startIndex + 1; j < nums.length; j++){
                if(nums[startIndex] == nums[j]){
                    foundDuplicate = true;
                    break;
                }
            }
            if(foundDuplicate){
                break;
            }
        }
        return foundDuplicate; 
    }
}