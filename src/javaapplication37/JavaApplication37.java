
package javaapplication37;
import java.util.Scanner;
public class JavaApplication37 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Sentence");
        String str=sc.nextLine();
        int charCount=0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)!=' ')
            {
                charCount++;
            }
        }
        String words[]=str.split(" ");
        int wordCount=words.length;
        int vowelCount=0;
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
            {
                vowelCount++;
            }
        }
        System.out.println("Characters(without spaces):"+charCount);
        System.out.println("Words:"+wordCount);
        System.out.println("Vowels:"+vowelCount);

    }
    
}
