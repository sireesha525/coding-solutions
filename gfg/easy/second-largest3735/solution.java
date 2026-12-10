class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
       int max = -1;
       int second = -1;
       for (int x : arr){
           if(x > max){
               second = max;
               max = x;
           }
           else if(x > second && x != max){
               second = x;
           }
       }
       return second;
    }
}

       