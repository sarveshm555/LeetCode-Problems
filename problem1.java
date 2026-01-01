import java.util.Scanner;
public class problem1{
    public static void main(String args[]){
        int[] nums={1,2,3,5,5,5,2,5};
        int val=5;
        int len=removeElement(nums,val);
        for(int i=0;i<len;i++){
            System.out.print(nums[i]+" ");
        }
    }
    static int removeElement(int[] nums,int val){
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[k]=nums[i];
                k++;
            }
        }
        return k;
    }
}