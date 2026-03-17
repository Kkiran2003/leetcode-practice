import java.util.Arrays;
import java.util.HashMap;

public class twoSum {
    public int[] sum(int[] nums , int target){
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i = 0; i<nums.length;i++){
            int req_num = target - nums[i];
            if(hm.containsKey(req_num)){
                return new int[]{hm.get(req_num), i};
            }
            else{
                hm.put(nums[i],i);
            }
        }
        return new int[]{};
    }
    public static void main(String[] args) {
        twoSum s = new twoSum();
      int[] arr = {3,2,4};
      int target = 6;
      int[] result = s.sum(arr,target);

      System.out.println(Arrays.toString(result));

    }
}




