class Solution {
    public boolean hasDuplicate(int[] nums) {
       boolean foundDuplicate = false;
        HashSet<Integer> list = new HashSet<Integer>();
        for(int startIndex = 0; startIndex < nums.length; startIndex++){
            if(!list.contains(nums[startIndex])){
                list.add(nums[startIndex]);
            }
            else {
                foundDuplicate = true;
                break;
            }
        }
        return foundDuplicate;
    }
}