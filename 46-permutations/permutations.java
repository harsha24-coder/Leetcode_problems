class Solution {
   static int fun(int number) {
    if (number <= 1) {
        return 1;
    }
    return number * fun(number - 1);
}
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> arrays = new ArrayList<>();
        
        int n = nums.length;
        int number = fun(n);
       
        int num =1;
        
        while ( num <= number){
                        List<Integer> tempList = new ArrayList<>();

            for (int x : nums) {
                tempList.add(x);
            }

            arrays.add(tempList);

        int i= n-2;
        while(i>=0 && nums[i]>= nums[i+1]){
            i--;
        }
        if(i >=0){
            int j = n-1;
            while(nums[j]<=nums[i]){
                j--;
            }
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;

        }
        int l = i+1;
        int r = n-1;
        while(l < r){
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;

            l++;
            r--;
        }
        num++;
        }
        return arrays;
    }
}