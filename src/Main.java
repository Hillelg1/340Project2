import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       int[][] testCases = {{3,6,9,2,4,9,1,7,3,0,8,2,1,2,9,5,7,2,8,5},{0,6,3,1,2,6,3,5,2,4,1,3,5,6,1,4,2,2,5,7},{2,1,4,2,5,4,5,3,5,2,0,1,1,0,2,3,2,4,0,3}};
       for(int[] testCase: testCases){
           System.out.println("Page-Reference String: " + Arrays.toString(testCase));
            int W = OPT(testCase);
            int Y = LRU(testCase);
            System.out.println("OPT: [" + W + "] LRU: [" + Y + "]");
       }
    }

    public static int OPT(int[] testCase){
        int count = 0;
        HashMap<Integer, Queue<Integer>> nextIndex = new HashMap<>();

        for(int i = 0;i<testCase.length;i++){
            Queue<Integer> indexes = nextIndex.getOrDefault(testCase[i], new LinkedList<Integer>());
            indexes.offer(i);
            nextIndex.put(testCase[i], indexes);
        }

        int[] pageTable = {-1,-1,-1};
        for (int k : testCase) {
            nextIndex.get(k).poll();
            boolean inTable = false;
            for (int j = 0; j < 3; j++) {
                if (pageTable[j] == k) {
                    inTable = true;
                    break;
                }
                if (pageTable[j] == -1) {
                    pageTable[j] = k;
                    inTable = true;
                    count++;
                    break;
                }
            }
            if (inTable) continue;
            count++;
            int firstPageNextSeen = searchNextAppearence(nextIndex, pageTable[0]);
            if (firstPageNextSeen == -1) {
                pageTable[0] = k;
                continue;
            }
            int secondPageNextSeen = searchNextAppearence(nextIndex, pageTable[1]);
            if (secondPageNextSeen == -1) {
                pageTable[1] = k;
                continue;
            }
            int thirdPageNextSeen = searchNextAppearence(nextIndex, pageTable[2]);
            if (thirdPageNextSeen == -1) {
                pageTable[2] = k;
                continue;
            }
            if (firstPageNextSeen > secondPageNextSeen && firstPageNextSeen > thirdPageNextSeen) {
                pageTable[0] = k;

            } else if (secondPageNextSeen > thirdPageNextSeen) {
                pageTable[1] = k;
            } else pageTable[2] = k;
        }

        return count;
    }

    public static int LRU(int[] testCase){
        int count = 0;
        int capacity = 3;
        LinkedHashSet<Integer> pageTable = new LinkedHashSet<>(3);
        for(int page : testCase){
            if(pageTable.contains(page)){
                pageTable.remove(page);
                pageTable.add(page);
            }
            else{
                count++;
                if (pageTable.size()==capacity){
                    pageTable.remove(pageTable.getFirst());
                }
                pageTable.add(page);
            }
        }
        return count;
    }

    public static int searchNextAppearence(HashMap<Integer, Queue<Integer>> nextIndex, int target){
        Queue<Integer> indexes = nextIndex.get(target);
        if(indexes.isEmpty())return -1;
        return indexes.peek();
    }
}