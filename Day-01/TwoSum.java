class Solution {
    public int[] twoSum(int[] nums, int target) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                 if(nums[i]+nums[j] == target){
                    return new int[]{i,j};
                 }
            }
          
            

        }
        return new int[]{};

        
    }
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int n =sc.nextInt();
        int target=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<nums.length;i++){
            nums[i]=sc.nextInt();
            
            
        }
        Solution obj=new Solution();
        System.out.println(obj.twoSum(nums,target));
        return;
    }
}
