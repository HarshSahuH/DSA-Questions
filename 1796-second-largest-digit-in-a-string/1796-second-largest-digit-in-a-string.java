class Solution {
    public int secondHighest(String s) {
        int firstLargest = Integer.MIN_VALUE;
        int secondLargest = -1;

        for(int i=0; i<s.length(); i++){
            char curr = s.charAt(i);             
            if(curr >= '0' && curr <= '9'){
                firstLargest = Math.max(firstLargest,curr);
            }
        }
        char firstLarg = (char)firstLargest; 

        //System.out.println("FistLargest "+firstLarg); 

        for(int i=0; i<s.length(); i++){
            char curr = s.charAt(i);
            if(curr >= '0' && curr <= '9' && curr < firstLarg){
                secondLargest = Math.max(curr,secondLargest);
            }
        }
        
        if(secondLargest == -1){
            return -1;
        }

        char secLarg = (char)secondLargest; 
        //System.out.println("Second Largest " + secLarg); 
        
        return secLarg-'0';
    }
}