package com.epam.rd.autotasks.meetautocode;

import java.util.Scanner;

public class ElectronicWatch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int seconds = scanner.nextInt();
        
        int hours = (seconds / 3600)%24;
        
        int minutes = (seconds % 3600)/60;
        
        int sec = seconds % 60;
        
        String minStr = (minutes < 10) ? "0" + minutes : String.valueOf(minutes);
        String secStr = (sec < 10) ? "0" + sec : String.valueOf(sec);
        
        System.out.println(hours + ":" + minStr + ":" + secStr);
        
        scanner.close();
    }
}
