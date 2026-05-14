package com.example;

import java.util.*;

public class App 
{
    public static void main( String[] args )
    {
        Scanner sc=new Scanner(System.in);
        System.out.println( "enter the a value");
        int a=sc.nextInt();
        System.out.println( "enter the b value");
        int b=sc.nextInt();
        
        if(a>b) {
            System.out.println(a + " is greater");
           }
        else {
            System.out.println(b + " is greater");
           }
        sc.close();
    }
}
