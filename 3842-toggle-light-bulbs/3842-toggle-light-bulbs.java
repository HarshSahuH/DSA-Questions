class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();

        int arr[] = new int[101];
        Arrays.fill(arr,0);
        
        for(int i=0; i<bulbs.size(); i++){
            if(arr[bulbs.get(i)] == 0){
                 arr[bulbs.get(i)] = 1;
            }else{
                arr[bulbs.get(i)] = 0;
            }
           
        }
        for(int i=1;i<=100; i++){
            if(arr[i] == 1){
                ans.add(i);
            }
        }
        return ans;
    }
}