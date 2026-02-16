import java.util.Arrays;

public class RearrangeWordsSolver {
    public String wordSolver(String str) {
        String[] words = str.split(" ");
        for (int i = 0; i < words.length-1; i++) {
            for (int j = 0; j < words.length-1-i; j++) {
                if (words[j+1].length() < words[j].length()) {
                    String temp = words[j];
                    words[j] = words[j+1];
                    words[j+1] = temp;
                }
            }
        }
            StringBuilder builder = new StringBuilder();
            for (int i = 0; i < words.length; i++) {
                builder.append(words[i]);
                if(i<words.length-1) builder.append(" ");
            }
            String result = builder.toString();
            result = result.toLowerCase();
            char first =  Character.toUpperCase(result.charAt(0));

            return first + result.substring(1);
        }
    public static void main(String args[]){
        RearrangeWordsSolver rs=new RearrangeWordsSolver();
        System.out.println(rs.wordSolver("Keep calm and carry on"));
        System.out.println(rs.wordSolver("To be or not to be"));
        System.out.println(rs.wordSolver("Leetcode makes me happy"));

    }
}
