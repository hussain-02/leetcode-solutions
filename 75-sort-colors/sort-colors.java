class Solution {
    public void sortColors(int[] nums) {
        int low = 0 ;
        int mid = 0;
        int high = nums.length - 1;

        while(mid <= high){
            if(nums[mid] == 0){
                nums[mid] = nums[low];
                nums[low] = 0;
                low++;
                mid++; 
            }else if(nums[mid] == 1){
                mid++;
            }else{
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }

        // //TC:O(N)
        // int countZero = 0;
        // int countOne = 0;
        // int countTwo = 0;


        // for(int i : nums){
        //     if(i == 0 ){
        //         countZero++;
        //     }
        //     else if(i == 1 ){
        //         countOne++;
        //     }else{
        //         countTwo++;
        //     }
        // }

        // int idx = 0;
        // while(countZero > 0){
        //     nums[idx++] = 0;
        //     countZero--;
        // }

        // while(countOne > 0){
        //     nums[idx++] = 1;
        //     countOne--;
        // }

        // while(countTwo > 0){
        //     nums[idx++] = 2;
        //     countTwo--;
        // }
    }
}