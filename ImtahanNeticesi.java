package yenipabka;

import java.util.Scanner;

public class ImtahanNeticesi {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("Imtahan Balini Daxil edin");
        int score = sc.nextInt();

        if (score >= 51) {
            System.out.println("Təbrik edirik, siz imtahandan keçdiniz!");
        } else {
            System.out.println("Imtahandan Kesildiniz!");
        }
    }
}



