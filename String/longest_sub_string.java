import java.util.*;
class longest_sub_string{
    public static void main(String args[]){
        Scanner a=new Scanner(System.in);
        String str=a.nextLine();
        int maxlength=0;
        String longestword="";
        for(int i=0;i<str.length();i++){
            String word="";
            for(int j=i;j<str.length();j++){
                char ch=str.charAt(j);
                if(word.indexOf(ch)!=-1){
                    break;
                }
                word+=ch;
                if(word.length()>maxlength){
                    maxlength=word.length();
                    longestword=word;
                }

            }
        }
        System.out.println("Longest word: " + longestword);
        System.out.println("Length: " + maxlength);

    }

}