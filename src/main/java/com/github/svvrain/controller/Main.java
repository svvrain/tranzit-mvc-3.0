package com.github.svvrain.controller;

import com.github.svvrain.model.Item;
import com.github.svvrain.model.LocalStorage;
import com.github.svvrain.view.Monitor;

import java.util.Scanner;

public class Main {

    public static void printLogo() {

        System.out.println("----------------------------------------------------");
        System.out.println("****************************************************");
        System.out.println("  _____  _____  __  __  ____  _____  ____  _________");
        System.out.println(" / ____||_   _||  \\/  ||  _ \\|_   _|/ __ \\|___  |");
        System.out.println("| (___    | |  | \\  / || |_) | | | | |  | |  / / ");
        System.out.println(" \\___ \\   | |  | |\\/| ||  _ <  | | | |  | | / /  ");
        System.out.println(" ____) | _| |_ | |  | || |_) |_| |_| |__| |/ /__ ");
        System.out.println("|_____/ |_____||_|  |_||____/|_____|\\____/|_____|");
        System.out.println("----------------------------------------------------");
        System.out.println("****************************************************");
        System.out.println("----------------------------------------------------\n\n");
    }

    public void exit() {
        System.exit(0);
    }


    public static void main(String[] args) {
        Main main = new Main();
        Scanner sc = new Scanner(System.in);
        Monitor monitor = new Monitor(sc);
        LocalStorage localStorage = new LocalStorage();

        main.printLogo();

        while (true) {

            int answer = monitor.showMainMenu();
            switch (answer) {
                case 0:
                    main.exit();
                    break;

                case 1:
                    Item getItemMonitor = monitor.getInputItem();
                    if (getItemMonitor != null) {
                        boolean resultat = localStorage.reg(getItemMonitor);
                        if (resultat) System.out.println("The Item has been added");
                        else System.out.println("The Item has't been added");
                    }
                    break;
                case 2:
                    localStorage.show();
                    int countItemInNabor = localStorage.getNabor().size();
                    int getDeleteItem = monitor.getDeleteItem(countItemInNabor);
                    boolean result = localStorage.delete(getDeleteItem);
                    if (result) System.out.println("The Item has been deleted");
                    else System.out.println("The Item has't been deleted");
                    break;
                case 3:
                    localStorage.show();
                    break;

            }

        }

    }
}