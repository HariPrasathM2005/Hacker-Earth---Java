/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.techwebdocs.javaanagrams;

/**
 *
 * @author mohar
 */
import java.util.*;
import java.io.*;
import java.util.HashMap;
import java.util.Map;
public class JavaAnagrams 
{
    public static void Display(Map<Character,Integer> val)
    {
        for(Character i:val.keySet())
        {
            System.out.println("key: "+i+"  Value: "+val.get(i));
        }
    }
    public static void main(String[] args) 
    {
        String str1,str2,Str1,Str2;
        Scanner sc=new Scanner(System.in);
        Str1=sc.nextLine();
        Str2=sc.nextLine();
        str1=Str1.toLowerCase();
        str2=Str2.toLowerCase();
        Map<Character,Integer> String1=new HashMap<>();
        Map<Character,Integer> String2=new HashMap<>();
        for(int i=0;i<str1.length();i++)
        {
            if(String1.containsKey(str1.charAt(i)))
            {
                int c=String1.get(str1.charAt(i));
                String1.replace(str1.charAt(i), c+1);
            }
            else
            {
                String1.put(str1.charAt(i),1);
            }
        }
        for(int i=0;i<str2.length();i++)
        {
            if(String2.containsKey(str2.charAt(i)))
            {
                int c=String2.get(str2.charAt(i));
                String2.replace(str2.charAt(i), c+1);
            }
            else
            {
                String2.put(str2.charAt(i),1);
            }
        }
        //Display(String1);
        //System.out.println("\n");
        //Display(String2);
        if(String1.equals(String2))
        {
            System.out.println("Anagrams");
        }
        else
        {
            System.out.println("Not Anagrams");
        }
        
    }
}
