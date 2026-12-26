class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        int ans[]=new int[k];
        for(int i:nums)
        {
            hm.put(i,hm.getOrDefault(i,0)+1);
        }

        List<List<Integer>> buck=new ArrayList<>();
        for(int i=0;i<=nums.length;i++)
        {
            buck.add(new ArrayList<>());
        }
        for(int v:hm.keySet())
        {
            int freq=hm.get(v);
            buck.get(freq).add(v);
        }
        int c=0;
        for(int i=buck.size()-1;i>=1;i--)
        {
            
            for(int f:buck.get(i))
            {
                ans[c]=f;
                c++;
                if(c==k)
                {
                    return ans;
                }
            }
            
        }
        return ans;
            
    }

}
