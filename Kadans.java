public class Kadans {

    static int [] maxSum(int[] arr) {

        int currSum = 0;
        int start = 0;
        int end = -1;
        int ansStart = -1;
        
        int maxSum = 0;
        for (int i=0;i<arr.length;i++) {
            currSum += arr[i];

            if (currSum > maxSum) {
                maxSum = currSum;
                ansStart = start;
                end = i;

            }
            if (currSum < 0) {
                currSum = 0;
                start = i+1;

            }
        }

        return new int[] {ansStart,end};
    }

    public static void main(String[] args) {

        int[] arr = { -3, 4, 5, -4, 1, 2, 0, -1 };
        
        int [] ans = maxSum(arr);
        for (int i = 0;i<2;i++) {
            System.out.print(ans[i]+" ");
        }
    }
}