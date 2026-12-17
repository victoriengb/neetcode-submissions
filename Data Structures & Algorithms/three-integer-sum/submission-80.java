class Solution {
    //11h35PM - 11h41PM (wrong hypothesis : started thinking like the array is sorted when the problem statement warns against sorting)
    // i : index of the first element in the result, indicates the other two other elements complementary to obtain 0. It is incremented after leaving the inner loop
    // j, k : index the second and third element in the result : 

    // outer loop iterates through the first element : i < j
    // inner loop iterates through second and third element : j < k

    // 23h44 - 23h47 : I have to go through every combination of triplet (i, j, k) with i < j < k and get the answers (I don't have to check for > relation as addition is commutative and associative)

    // 11h47PM - 00h00
    // bugs : threeSum added outside if statement
    //        duplicate solution returned for nums=[0,0,0,0]
    // 00h08 - solutions :
    // First bug is trivial
    // 00h08 - 00h16 : For second one, I could use a Set but space should be O(1). The solution is however trivial once you know contains for List objects compare the contents of the lists (adds complexity though...)
    // 0016 - 00h36 - bug : I reuse indexes
    // Lesson : when facing a bug try to explain why your code doesn't work and not why it should work. The machine is rarely wrong. In fact, scratch that, just assume it is never wrong and you are.
    // 00h53 : the bug that has been keeping me is [[-1,0,1],[-1,1,0]] with result [[-1,0,1],[-1,1,0]] instead of [[-1,0,1]]
    // My test only evaluates if the indices are different but I want the solutions in any given order to be different
    // I'll cheat and hardcode the permutation
    // For a large number of permutations, I'd have written a method to do it.
    // 01h16 : Deciding against cheating for I estimated a general permutation method would be O(n!). There should be a more optimal solution without testing the permutations. I should put better safeguards so that I don't event consider identical triplets. By the way, a Set wouldn't filter duplicate solutions if the order is not preserved
    // I thought of comparing the sum of two solutions' elements as a + b = c + d iff {a, b} = {c, d} and thus d, e respectively the complementaries of a + b and c + d are equal. As inequality is transitive, once we compare each solutions step by step, we guaranty that they are not equal.
    // If I was allowed to sort, it would be so trivial...
    // My idea with additions work if the sums are equal but if they are not, it does not mean the two solution are not equivalent
    // I chose to leverage the contains method of List interface (note : to generalize, we'd compare the two lists' size then iterate through one. If it doesn't contain at least one element, we return false else we return true)
    // I should not increment j and k simultanously. For instance with input : nums=[-2,0,1,1,2] actual output : [[-2,1,1]] expected output : [[-2,0,2],[-2,1,1]]
    // I was confident in my solution and as printing candidate outputs led to time limit exceeded error, I couldn't check with the logs if the algorithm was wrong (Should I have run an example by hand ? I feel it is too time consuming to be practical in an interview...)
    // I made a mistake before : I was incrementing the indices with an increment of 1 wherehas it should be 2 because the next indices of each have been visited during the previous step or will be visited with an increment of 2
    // Let us forget the +2 increment, I should really stop overcomplicating things to play smart...
    // I made a mistake moreover, inequality is not transitive, I even stated it for another problem...
    // For my log problem, I could have just used a StringBuilder 🤦🏿
    // What a great thing to have the log ! I can see the result I am missing for my new bug however, I am not adding it...
    // Bug found, a solution not yet added is considered already present
    // Understood the bug, if all elements of the non-added solution are the same and a single one is contained within an added solution, the contains method will return true as it doesn't consider the frequency. I should try containsAll... Well it doesn't consider the frequencies neither... I am so dumb, equals does the trick...
    // 03h47AM : equals doesn't do the trick, I may have even tried it before... I'll be damned if I still don't use sort at this hour of the night...
    // 03h59AM : Well time limit exceeded, we're moving forward. However, I am going to sleep. Tomorrow, I'll try finding a more optimal solution without sorting... I'll need to reduce the answer space as right now, I need to check every possible combinations i, j, k with i < j < k. This is way too inefficient...
    // I should learn to read... Neetcode never said not to sort but just warned us that sorting use extra space (O(n) in Python) and that it doesn't count for the O(1) space complexity 🤦🏿
    // 04h08 : redoing the problem while sorting
    // By the way +2 increments make us miss many cases...
    // 04h28AM : still not sleeping, which I really should. Last attempt then I sleep.
    // 04h33AM : Printed the sorted array and got a great idea thanks to seeing the array on screen.
    // Step 1 : I take two pointers at the beginning and one at the end.
    // Step 2 : If the 3sum is equal to 0 I add it, if it is strictly inferior to 0 then the elements at the beginning are too low, I have to move the greatest element first, test for equality to 0 and then move the second element, test for equality to 0. If the 3 sum is strictly superior to 0, I move the element at the end to the left.
    // 05h32AM : I am still returning duplicate solutions...

    // 09h49AM : Let us try and finally finish this problem
    // 10h17AM : My indices' management is flawed. I miss many cases. Single for loop doesn't seem to cut it...
    // 10h22 : new approach
    // I am really struggling with duplicate solutions...
    // Let us remove any attempt to solve the issue and then implement a simple way to prevent it
    // 11h16AM : I am really not improving => pause
    // 11h31 : Well, I've finally had enough, I am going to look into a hint
    // 11h53 : I am so dumb... Thanks to the hint, I realized that I can just run a 2Sum on [nums[i + 1], nums[nums.length - 1]] with -nums[i] as a target then it will add the triplet (target, index_j, index_k) to the threesums list. As long as we don't find a new target, we increment i and we keep on as long as i < nums.length - 2
    // 12h39 : Pause
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));

        List<List<Integer>> threeSums = new LinkedList<List<Integer>>();
        // [-4, -3, -2, -1, -1, 0, 0, 1, 2, 3, 4]
        for (int i = 0 ; i < nums.length - 2 ; i++){
            if (i > 0 && nums[i] == nums[i - 1])
                continue;
            List<List<Integer>> candidateThreeSum = twoSumSortedArray(nums, -nums[i], i + 1);
            if (!candidateThreeSum.isEmpty())
                threeSums.addAll(candidateThreeSum);
        }
        /*
        int i = 0, j = 1, k = nums.length - 1;
        for ( ; i < j ; ){
            if (i > 0 && nums[i] == nums[i - 1]){
                if (i > nums.length - 3)
                    break;
                i++;
                j = i + 1;
                continue;
            }
            for ( ; j < k ; j++){
                int buffer = j;
                if (k < nums.length - 1 && nums[k] == nums[k + 1])
                    break;
                if (j >= i + 2 && nums[j] == nums[j - 1])
                    continue;
                addIfThreeSum(threeSums, nums[i], nums[j], nums[k]);
                if (nums[k] == nums[i])
                    break;
            }
            if (nums[k] == nums[i])
                break;
            j = i + 2;
            i++;
            if (j >= k){
                k--;
                if (k < 3)
                    break;
                i = 0;
                j = 1;
            }
        }
        // Well I deduced that I misplaced this initialization without looking at the code, ain't I improving ?
        // 05h38AM : I feel bad going to sleep without having solved the problem but it would become a wrong habit to postpone my sleep to solve a problem...

        /*
        boolean toggleIncrementIndexJ = true;
        addIfThreeSum(threeSums, nums[0], nums[1], nums[nums.length - 1]);
        */

        /*
        if (nums.length == 3)
            return threeSums;
        for (int i = 0, j = 1, k = nums.length - 1 ; ; ){
            System.out.println(i + " " + j + " " + k);
            if (nums[i] + nums[j] + nums[k] > 0){
                k--;
                if (nums[k + 1] == nums[i]){
                    return threeSums;
                }
                if (j >= k)
                    break;
                else if (nums[k] == nums[k + 1])
                    continue;
            }else if (nums[i] + nums[j] + nums[k] < 0){
                if (toggleIncrementIndexJ){
                    j++;
                    if (j >= k)
                        break;
                    toggleIncrementIndexJ = false;
                }else{
                    i++;
                    if (i >= j)
                        break;
                    toggleIncrementIndexJ = true;
                }
                boolean addedThreeSum =                 addIfThreeSum(threeSums, nums[i], nums[j], nums[k]);
            }
            System.out.println(i + " " + j + " " + k);
            System.out.println("*********************");
        }
        */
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
    /*
    private static boolean addIfThreeSum(List<List<Integer>> threeSums, int a, int b, int c){
        if (a + b + c == 0){
            threeSums.add(List.of(a, b, c));
            return true;
        }
        return false;
    }
    */
}
