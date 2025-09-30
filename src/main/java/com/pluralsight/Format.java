package com.pluralsight;

public class Format {

    //this is the method we call our other
    public static void main(String[] args) {

        String first = "Alex";
        String last = "Johnson";

        String fullName = formatName(first, last);

        System.out.println(fullName);


    }

    public static String formatName(String first, String last){
        return last + ", " + first;


    }
}
