public class ShortestPalindrome {
    public String solve(String str){
    StringBuilder builder=new StringBuilder();
    builder.append(str);
    for(int i=0;i<str.length()/2;i++){
        int index=(str.length()-1)/2;
        if(str.charAt(index-(i+1))>0&&str.charAt(index-i)==str.charAt(index+i)) builder.insert(0,str.charAt(index));
        index++;

    }
    builder.insert(0,str.charAt(str.length()-1));
    return builder.toString();
    }
    public static void main(String[] args){
        ShortestPalindrome sp=new ShortestPalindrome();
        System.out.println(sp.solve("aacecaaa"));
        System.out.println(sp.solve("abcd"));
        System.out.println(sp.solve("race"));
    }
}
