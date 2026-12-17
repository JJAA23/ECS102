// SocialMedia
// __________________________
// - posts : ArrayList<String>
// _______________________________________
// + SocialMedia(filename : String) 1pts
// + postsWithLength(minLength : int) : int 2pt
// + postsWithHashtag(hashtag : String) : ArrayList<String> 2pt
// + main(args : String[]) : void 5pts


import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class SocialMedia {
    private ArrayList<String> posts;

    public SocialMedia(String filename) {
        posts = FileOperator.getStringData(filename);
    }

    public int postsWithLength(int minLength) {
        int count = 0;
        for (int i = 0; i < posts.size(); i++) {
            String post = posts.get(i);
            if (post.length() >= minLength) {
                count++;
            }
        }
        return count;
    }

    public ArrayList<String> postsWithHashtag(String hashtag) {
        ArrayList<String> list = new ArrayList<>();
            for(String p:posts) {
                if (p.indexOf(hashtag)!=-1) {
                    list.add(p);
                }
            }
        return list;
    }

    public static void main(String[] args) {
        SocialMedia s1 = new SocialMedia("sample1.txt");
        System.out.println(s1.postsWithLength(25));
        
    }
    
}