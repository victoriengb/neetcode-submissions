class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> threeSums = new LinkedList<List<Integer>>();

        for (int i = 0 ; i < nums.length - 2 ; i++){
            if (i > 0 && nums[i] == nums[i - 1])
                continue;
            List<List<Integer>> candidateThreeSum = twoSumSortedArray(nums, -nums[i], i + 1);
            if (!candidateThreeSum.isEmpty())
                threeSums.addAll(candidateThreeSum);
        }
        return threeSums;
    }

    private static List<List<Integer>> twoSumSortedArray (int[] numbers, int target, int startIndex){
        List<List<Integer>> threeSums = new LinkedList<List<Integer>>();
        for (int j = startIndex, k = numbers.length - 1 ; j < k ; ){
            if ((k < numbers.length - 1 && numbers[k] == numbers[k + 1]) || (j > startIndex + 1 && numbers[j] == numbers[j - 1])){
                if (k < numbers.length - 1 && numbers[k] == numbers[k + 1])
                    k--;
                if (j > startIndex + 1 && numbers[j] == numbers[j - 1])
                    j++;
                continue;
            }
            if (numbers[j] + numbers[k] < target){
                j++;
            }else if (numbers[j] + numbers[k] > target){
                k--;
            }else{
                threeSums.add(List.of(-target, numbers[j], numbers[k]));
                k--;
                j++;
            }
        }
        return threeSums;
    }
}
