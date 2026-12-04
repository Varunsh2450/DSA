class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer,Boolean> sMap = new HashMap<>();
        int longestlength = 0;
        for(int num:nums){
            sMap.put(num,Boolean.FALSE);
        }
        for(int num:nums){
           int currlen = 1;
           sMap.put(num,Boolean.TRUE);
           int nextNum = num+1;
           while(sMap.containsKey(nextNum) && sMap.get(nextNum)==Boolean.FALSE){
               currlen++;
               sMap.put(nextNum,Boolean.TRUE);
               nextNum++;
           }
           int prevNum = num-1;
           while(sMap.containsKey(prevNum) && sMap.get(prevNum)==Boolean.FALSE){
                 currlen++;
                 sMap.put(prevNum,Boolean.TRUE);
                 prevNum--;
           }
           longestlength = Math.max(longestlength,currlen);
        }
        return longestlength;
    }
}