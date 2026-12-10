class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int to = 0;
        int curr = 0;

        HashMap<Integer, Integer> m = new HashMap<>();
        m.put(0,1);
        for(int num : nums){
            curr += num;

            
            if(m.containsKey(curr - goal)){
                to += m.get(curr-goal);
            }
            m.put(curr, m.getOrDefault(curr ,0)+1);
        }
        return to;
    }
}