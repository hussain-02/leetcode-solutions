class Solution {
    public void sortColors(int[] nums) {


        //TC:O(N)
        int countZero = 0;
        int countOne = 0;
        int countTwo = 0;


        for(int i : nums){
            if(i == 0 ){
                countZero++;
            }
            else if(i == 1 ){
                countOne++;
            }else{
                countTwo++;
            }
        }

        int idx = 0;
        while(countZero > 0){
            nums[idx++] = 0;
            countZero--;
        }

        while(countOne > 0){
            nums[idx++] = 1;
            countOne--;
        }

        while(countTwo > 0){
            nums[idx++] = 2;
            countTwo--;
        }
    }
}