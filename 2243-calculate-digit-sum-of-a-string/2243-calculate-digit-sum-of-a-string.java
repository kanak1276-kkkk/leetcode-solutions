class Solution {
    public String digitSum(String s, int k) {
        // Continue rounds as long as the string length is greater than k
        while (s.length() > k) {
            StringBuilder nextS = new StringBuilder();
            
            // Step through the string in chunks of size k
            for (int i = 0; i < s.length(); i += k) {
                int sum = 0;
                
                // Sum digits in the current group, making sure not to go out of bounds
                for (int j = i; j < i + k && j < s.length(); j++) {
                    sum += s.charAt(j) - '0';
                }
                
                // Append the sum of the group to the new string
                nextS.append(sum);
            }
            
            // Update s for the next round
            s = nextS.toString();
        }
        
        return s;
    }
}
