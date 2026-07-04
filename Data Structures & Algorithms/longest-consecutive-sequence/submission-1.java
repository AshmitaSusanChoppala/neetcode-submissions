class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> num_set = new HashSet<>();

        for(int num : nums){
            num_set.add(num);
        }

        int max = 0;

        for(int i=0; i<nums.length; i++){
            int current = nums[i];
            int seq = 1;

            if(!num_set.contains(current-1)){
                while(num_set.contains(current+1)){
                    current++;
                    seq++;
                }
                max = Math.max(max, seq);
            }
        }
        return max;
    }
}
