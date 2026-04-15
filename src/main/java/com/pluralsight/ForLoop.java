package com.pluralsight;

public class ForLoop {
    public static void main(String[] arg) throws InterruptedException{
        for (int i = 10; i > 0; i--){
            System.out.println(i);
            Thread.sleep(1000);
            if(i == 1) {

                System.out.println("Launch!");
            }

        }
    }
}
