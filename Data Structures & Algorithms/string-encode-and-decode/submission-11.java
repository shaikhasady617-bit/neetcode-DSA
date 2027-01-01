class Solution {

    public String encode(List<String> strs) {
     
        StringBuilder sp=new StringBuilder();
        
       for(String str:strs){    
        sp.append(str.length()).append("#").append(str);
       
       }

        return sp.toString();

    }

    public List<String> decode(String str) {
        List<String> strlist= new ArrayList<>();
        StringBuilder sp=new StringBuilder(str);
        String s = sp.toString();
        int i=0;
        while(i<s.length()){
            int j=i;

            while(s.charAt(j) != '#'){
                j++;
            }

            int len=Integer.parseInt(s.substring(i,j));
            int start=j+1;
            int end=start+len;

            strlist.add(s.substring(start,end));
            i=end;
        }
        return strlist;
    }
}
