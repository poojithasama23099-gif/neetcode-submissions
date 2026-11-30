class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i])){
                return true;
            }//if element already exists then its has duplicates so returned true.
            set.add(nums[i]); // if it dosen't conatin in set then add 
        }
     return false;   
}
}