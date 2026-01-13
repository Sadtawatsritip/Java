package net.wow;

import java.util.Scanner;

public class tes6 {
    public static void main(String[] args){
        String fullname;
        int menu;

        Scanner scanner = new Scanner(System.in);
        System.out.println("ป้อนชื่อ : ");
        fullname = scanner.next();
        System.out.println("-----------------------------");
        System.out.println(" เมนูทักทาย");
        System.out.println("-----------------------------");
        System.out.println("1) Hello");
        System.out.println("2) Hi");
        System.out.println("3) Hey");
        System.out.println("-----------------------------");
        System.out.println("เลือกเมูน: ");
        menu = scanner.nextInt();
        System.out.println("-----------------------------");

        switch ( menu ){
            case 1 :
                System.out.println("Hello, " + fullname);
                break;
            case 2 :
                System.out.println("hi, "+ fullname);
                break;
            case 3 :
                System.out.println("Hey, " + fullname);
                break;
            case 4 :
                System.out.println("เลือกเมูนผิด...!");
        }

        System.out.println("-----------------------------");
    }

}
