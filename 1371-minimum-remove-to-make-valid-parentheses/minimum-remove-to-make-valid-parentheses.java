class Solution {
    public String minRemoveToMakeValid(String s) {
        int n=s.length();
        Stack<Integer> st=new Stack<>();
        char[] arr=s.toCharArray();
        for(int i=0; i<n; i++){
            if(s.charAt(i)=='('){
                st.push(i);
            }else if(s.charAt(i)==')'){
                if(!st.isEmpty()){
                    st.pop();
                }else{
                    arr[i]='#';
                }
            }
        }
        while(!st.isEmpty()){
            arr[st.pop()]='#';
        }
        StringBuilder sb=new StringBuilder();
        for(char ch: arr){
            if(ch!='#'){
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}