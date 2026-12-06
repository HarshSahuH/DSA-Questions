class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> s = new HashSet<>();
        int chainLen = 0;

        for(int num : nums){
            //put all the element in the set 
            s.add(num);
        }

        for(int num : s){
            if(!s.contains(num - 1)){
                // this might be starting of consicutive chain
                int count = 0;
                int curr = num;
                while(s.contains(curr)){
                    count++;
                    curr++;
                    chainLen = Math.max(count,chainLen);
                }
            }
        }

        return chainLen;
    }
}