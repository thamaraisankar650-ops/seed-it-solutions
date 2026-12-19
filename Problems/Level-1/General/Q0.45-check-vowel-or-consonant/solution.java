/**
 * Problem: Q0.45 - Check Vowel or Consonant
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-19
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch =Character.toLowerCase(sc.next().charAt(0));
        if("aeiou".indexOf(ch)!=-1)
          System.out.println("Vowel");
        else
          System.out.println("Consonant");
    }
}
