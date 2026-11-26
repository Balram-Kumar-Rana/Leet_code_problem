class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int count = 0 ;
        for(int i = 0 ; i < nums.length ; i++){
            int num = nums[i];
            if(num == 0 && digit == 0){
                count++;
            }
            while(num > 0){
                int rem = num % 10;
                if(rem == digit){
                    count++;
                }
                num = num /10;
            }
            
        }
        return count ;
        
    }
}