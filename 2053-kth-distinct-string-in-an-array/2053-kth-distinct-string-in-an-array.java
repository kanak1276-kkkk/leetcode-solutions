class Solution {
    public String kthDistinct(String[] arr, int k) {
        int distinctFound = 0;
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i].equals(arr[j])) {
                    count++;
                }}
            if (count == 1) {
                distinctFound++;
                if (distinctFound == k) {
                    return arr[i];
                }
            }
        }

        return "";
    }
}
