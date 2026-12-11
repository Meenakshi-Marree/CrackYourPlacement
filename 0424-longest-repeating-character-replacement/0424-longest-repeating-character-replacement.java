
class Solution {
    public int characterReplacement(String s, int k) {

        int left = 0;
        int maxFreq = 0;
        int maxLen = 0;

        int[] freq = new int[26];

        for (int right = 0; right < s.length(); right++) {

            // 1. Add the new character
            freq[s.charAt(right) - 'A']++;

            // 2. Find maximum frequency
            maxFreq = Math.max(maxFreq,
                    freq[s.charAt(right) - 'A']);

            // 3. Calculate window length
            int windowLen = right - left + 1;

            // 4. APPLY OUR FORMULA HERE
            if (windowLen - maxFreq > k) {

                // 5. Shrink the window
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            // 6. Update answer
            maxLen = Math.max(maxLen,
                    right - left + 1);
        }

        return maxLen;
    }
}
