
import java.util.*;

public class TwoSum {

    public record indexValue (int index, int value){}

    public int[] twoSum(int[] nums, int target){

        try {

            Map<Integer, Integer> possibleSum = new HashMap<>();

            for (int i = 0; i < nums.length; i++) {

                int subtractionResult = target - nums[i];

                if (possibleSum.containsKey(nums[i])) return new int[]{possibleSum.get(nums[i]), i};

                possibleSum.put(subtractionResult, i);

            }

            throw new IllegalArgumentException("target.cannot.be.found.for.given.array");

        } catch (IllegalArgumentException ie) {
            return new int[]{-1, -1};
        }
    }
}

//patrick0990


