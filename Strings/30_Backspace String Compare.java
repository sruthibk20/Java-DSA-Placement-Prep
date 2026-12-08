class Solution {
    public boolean backspaceCompare(String s, String t) {
        return process(s).equals(process(t));
    }
    public String process(String s){
        int skip=0;
        StringBuilder result = new StringBuilder();
        for(int i = s.length() - 1; i >= 0; i--){
            char ch = s.charAt(i);
            if(ch=='#'){
                skip++;
            }
            else if(skip>0){
                skip--;
            }
            else{
                result.append(ch);
            }
        }
        return result.toString();
    }
}


