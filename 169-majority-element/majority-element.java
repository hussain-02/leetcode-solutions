class Solution {
    public int majorityElement(int[] nums) {

        int res = 0;
        int majority = 0;
        Map<Integer,Integer> hm = new HashMap<>();
        for(int n : nums){
            hm.put(n,hm.getOrDefault(n,0)+1);

            if(hm.get(n) > majority){
                res = n;
                majority = hm.get(n);
            }
        }

        return res;
    }
}