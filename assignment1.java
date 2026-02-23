import java.util.*;
public class assignment1{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //  average of 3 numbers 

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int average = (a+b+c)/3;

        System.out.println(average);



        // area of square 

        int side = sc.nextInt();

        int areaofs = side*side;
        System.out.println(areaofs);

        // billing system


        System.out.println("----------billing System----------\n");

        System.out.println("enter price of pencil");
        float pencil = sc.nextFloat();

        System.out.println("enter price of pen");
        float pen = sc.nextFloat();


        System.out.println("enter price of eraser");
        float eraser = sc.nextFloat();


         float total = pen+pencil+eraser;
         System.out.println("item cost is : "+total);

       float gst = (total * 18f) / 100;

         System.out.println("18% GST is "+gst);

         float total_bill = total+gst;

         System.out.println("Total bill is "+total_bill);


       
    }
    
}
