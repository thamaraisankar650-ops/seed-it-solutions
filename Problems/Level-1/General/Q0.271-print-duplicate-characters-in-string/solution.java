/**
 * Problem: Q0.271 - Print Duplicate Characters in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-29
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s =sc.nextLine().toLowerCase();
       for(int i=0;i<s.length();i++){
      char ch =s.charAt(i);
      if (ch!= ' '&& s.indexOf(ch)!= s.lastIndexOf(ch) && s.indexOf(ch)==i){
        System.out.print(ch+" ");
      }
        
    }
    }
}
