package recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class _15_combination_sum_2 {
    public static void main(String[] args){
        int target = 4;
        //L9 YouTube Video
        int[] input_arr = {1,1,1,2,2};
        Arrays.sort(input_arr);


        System.out.println("Find all the combinations from the list "+ Arrays.toString(input_arr) +" whose sum = "+target);
        System.out.println("Note: Each number in the array may be used once and the combination should be unique.");

        //Recursive approach
        List<List<Integer>> ans = new ArrayList<>();
        findCombination(0, input_arr, target, ans, new ArrayList<>());
        System.out.println("Answer is :"+ ans);
    }

    private static void findCombination(int index, int[] input_arr, int target, List<List<Integer>> ans, List<Integer> ds) {
        if(target == 0){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=index; i<input_arr.length; i++){
            if(i > index && input_arr[i] == input_arr[i-1]) continue;
            if(input_arr[i] > target) break;

            ds.add(input_arr[i]);
            findCombination(i+1, input_arr, target-input_arr[i], ans, ds);
            ds.remove(ds.size() - 1);
        }
    }
}
