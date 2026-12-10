class Solution {
    public int[] separateDigits(int[] nums) {
        int size=0;
        for(int i=0;i<nums.length;i++){
            int n=nums[i];
            while(n!=0){
            int rem=n%10;
            size++;
            n=n/10;
            }
        }
        int[] arr=new int[size];
        int index=arr.length-1;
        for(int i=nums.length-1;i>=0;i--){
            int m=nums[i];
            while(m!=0){
                int rem=m%10;
                arr[index]=rem;
                m=m/10;
                index--;
            }
        }
        return arr;
    }
}