package com.mycompany.dangvanlong234;

import java.util.Scanner;

public class Dangvanlong234{
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Ho va ten:");
        String sentence = keyboard.nextLine();
        System.out.println(sentence);
        
        System.out.print("studentID:");
        int s = keyboard.nextInt();
        keyboard.nextLine();
        System.out.println(s);
        
        System.out.print("Hometown:");
        String hometown =keyboard.nextLine();
        System.out.println(hometown);
        
        System.out.print ("GPA:");
        float gpa = keyboard.nextFloat();
        keyboard.nextLine();
        System.out.println(gpa);
        
        System.out.print("mayjor:");
        String mayjor= keyboard.nextLine();
        System.out.println(mayjor);
        
        System.out.print("Scholarship(true/false):");
        boolean b = keyboard.nextBoolean();
        System.out.print(b);
        
        keyboard.close();
    }
}
