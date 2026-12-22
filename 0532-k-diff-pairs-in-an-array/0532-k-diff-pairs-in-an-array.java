class Solution {
    public int findPairs(int[] nums, int k) {
        if(k<0){
            return k;
        }
        HashSet<Integer> set=new HashSet<>();
        HashSet<Integer> duplicates=new HashSet<>();
        for(int num:nums){
            if(!set.add(num)){
                duplicates.add(num);
            }
        }
        if (k==0){
            return duplicates.size();
        }
        int count=0;
        for(int num:set){
            if(set.contains(num+k)){
                count++;

            }
        }
        return count;

        
    }
}