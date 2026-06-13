package data_structure;

import java.util.*;

public class MergeIntervals {

    public static int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
           //{{1,3},{2,6},{8,10},{15,18}}
        List<int[]> result = new ArrayList<>();

        int[] current = intervals[0];

        for (int i = 1; i < intervals.length; i++) {

            if (current[1] >= intervals[i][0]) {

                current[1] =
                        Math.max(current[1], intervals[i][1]);

            } else {

                result.add(current);

                current = intervals[i];
            }
        }

        result.add(current);

        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {

        int[][] intervals = {
                {2,6},
                {1,3},
                {15,18},
                {8,10}
        };

        int[][] ans = merge(intervals);

        for(int[] arr : ans) {

            System.out.println(
                    arr[0] + " " + arr[1]);
        }
    }
}
