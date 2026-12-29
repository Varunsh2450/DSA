class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> map = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            map.add(nums[i]);
        }
        int n = nums.length;
        for(int i=1;i<=nums.length;i++){
            if(!map.contains(i)){
                list.add(i);
            }
        }
       return list;
    }
}