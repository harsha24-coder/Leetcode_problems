class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[bulbs.size()];
        for(int i =0; i<arr.length; i++){
            arr[i] = bulbs.get(i);
        }
        int j =0;
        int i =0;
        Arrays.sort(arr);
        List<Integer> result = new ArrayList<>();
        while(i < arr.length){
            int count = 1;
            for( j = i+1; j<arr.length; j++){
                if(arr[i] == arr[j]){
                    count++;
                }else{
                    break;
                }
            }
            if((count % 2) != 0){
                result.add(arr[i]);
            }
            i = j;
        }
        return result;
    }
}