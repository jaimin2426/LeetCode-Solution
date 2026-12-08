class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int n = nums.length;
        int prefixmod = 0, result = 0;

        int[] modg = new int[k];
        modg[0] = 1;

        for(int num : nums){
            prefixmod = (prefixmod + num % k + k) % k;

            result += modg[prefixmod];
            modg[prefixmod]++;
        }

        return result;
    }
}