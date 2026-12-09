class Solution {
    public List<Integer> findSubstring(String s, String[] words) {

        List<Integer> ans = new ArrayList<>();

        if (s.length() == 0 || words.length == 0)
            return ans;

        int wordLen = words[0].length();
        int totalLen = wordLen * words.length;

        if (s.length() < totalLen)
            return ans;

        HashMap<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        for (int i = 0; i < wordLen; i++) {

            int left = i;
            int count = 0;

            HashMap<String, Integer> seen = new HashMap<>();

            for (int right = i; right + wordLen <= s.length(); right += wordLen) {

                String str = s.substring(right, right + wordLen);

                if (!map.containsKey(str)) {
                    seen.clear();
                    count = 0;
                    left = right + wordLen;
                    continue;
                }

                seen.put(str, seen.getOrDefault(str, 0) + 1);
                count++;

                while (seen.get(str) > map.get(str)) {

                    String temp = s.substring(left, left + wordLen);

                    seen.put(temp, seen.get(temp) - 1);

                    left += wordLen;
                    count--;
                }

                if (count == words.length) {
                    ans.add(left);
                }
            }
        }

        return ans;
    }
}
