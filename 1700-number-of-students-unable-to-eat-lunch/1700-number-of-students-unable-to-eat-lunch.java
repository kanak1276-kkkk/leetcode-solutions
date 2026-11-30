class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
     int[] counts = new int[2];
        for (int pref : students) {
            counts[pref]++;
        }

      
        for (int sandwich : sandwiches) {
            if (counts[sandwich] > 0) {
                counts[sandwich]--;
            } else {
                return counts[1 - sandwich];
            }
        }

        return 0;
    }
}
