class Solution {
    public boolean hasDuplicate(int[] nums) {
        LinkedHashSet<Integer> duplicate = new LinkedHashSet<>();
        for(int i = 0; i< nums.length; i++){
            int num = nums[i];
        if(duplicate.contains(num)){
            return true;
        }
        duplicate.add(num);
     }
return false;

         
  
    }
    }
