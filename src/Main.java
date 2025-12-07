//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       int[][] testCases = {{3,6,9,2,4,9,1,7,3,0,8,2,1,2,9,5,7,2,8,5},{0,6,3,1,2,6,3,5,2,4,1,3,5,6,1,4,2,2,5,7},{2,1,4,2,5,4,5,3,5,2,0,1,1,0,2,3,2,4,0,3}};
       for(int[] testCase: testCases){
            int opt = OPT(testCase);
            int lru = LRU(testCase);
       }
    }

    public static int OPT(int[] testCase){
        int count = 0;


        return count;
    }

    public static int LRU(int[] testCase){


        return 0;
    }

    public static int searchNextAppearence(int[] arr, int pos, int target){
        for(int i = pos + 1; i<arr.length;i++){
            if(arr[i] == target)return i;
        }
        return -1;
    }
}