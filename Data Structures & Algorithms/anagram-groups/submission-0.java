class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hm=new HashMap<>();
        List<List<String>> res;
        for(String s:strs)
        {
            char[] freq=new char[26];
            for(char c:s.toCharArray())
            {
                freq[c-'a']++;
            }
            String key=Arrays.toString(freq);
            if(hm.containsKey(key))
            {
                hm.get(key).add(s);
            }
            else
            {
                hm.put(key,new ArrayList<>());
                hm.get(key).add(s);
            }
            //System.out.println(hm);
        }

        res=new ArrayList<>(hm.values());
        return res;
    }
}
