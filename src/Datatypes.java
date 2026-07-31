public class Datatypes {
    public static void main(String[] args){
         /*
         What is a datatype ?
         A datatype defines what kind of data a variable can store

         Example -:

         int age = 15; -> this is an integer
         String name = "Java"; -> this ia a text
        */

        //  Primitive Datatypes:
        // - Basic built-in types, store actual values directly in memory.
        // - Fixed size, fast, no methods.
        // - Types: byte, short, int, long, float, double, char, boolean
        // - Example: int a = 10;

        int age = 15;
        float pi = 3.14f;  // "I need to append f at the end in Java, otherwise it will be considered as double."
        double d = 3.14889994000399992000;   // this is double

        boolean b = true;  // boolean

        char c = 'a';  // char datatype

        System.out.println(age);
        System.out.println(pi);
        System.out.println(d);
        System.out.println(b);
        System.out.println(c);


        // non-primitive datatype
        // - Store reference (address) to the object, not the actual value.
        // - Created by programmer (or built-in classes), have methods.
        // - Can be null.
        // - Types: String, Arrays, Classes, Interfaces, Collections, etc.
        // - Example: String s = "Hello";

        // array demonstration
        int[] marks ={1,2,3,4,5};
        System.out.println(marks[0]);
        System.out.println(marks[1]);
    }
}
