class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(nums[i], i);
        }
        for(int i=0; i<operations.length; i++){
            int oldval=operations[i][0];
            int newval=operations[i][1];
            int index=map.get(oldval);
            nums[index]=newval;
            map.remove(oldval);
            map.put(newval, index);
        }
        return nums;
    }
}