package com.github.svvrain.view;

import com.github.svvrain.model.Item;
import com.github.svvrain.tools.Hack;

import java.util.Scanner;

public class Monitor {

    Scanner s;


    public Monitor(Scanner s) {
        this.s = s;
    }

    public int showMainMenu() {
        while (true) {
            System.out.println("/////////////////////////////////////////////////////////////////////////");
            System.out.println("************************ГЛАВНОЕ МЕНЮ*************************************");
            System.out.println("1. Запись объектов в локальную память");                // reg.LocalStorage()
            System.out.println("2. Удаление объектов из локальной памяти");             // delete.LocalStorage()
            System.out.println("3. Вывод объектов из локальной памяти на консоль");     // show.LocalStorage()
            System.out.println("0. Выход из программы");                                // main.exit()
            System.out.println("/////////////////////////////////////////////////////////////////////////");

            int select = Hack.inputInt(s, 0, 3, "Select the item of the main menu");
            String sss = "";
            switch (select) {
                case 0:
                    sss = "Выход из программы";
                    break;
                case 1:
                    sss = "1. Запись объектов в локальную память\n";
                    break;
                case 2:
                    sss = "2. Удаление объектов из локальной памяти\n";
                    break;
                case 3:
                    sss = "3. Вывод объектов из локальной памяти на консоль\n";
                    break;

            }
            System.out.println("Вы выбрали: " + sss);

            return select;
        }
    }

    public Item getInputItem() {
        while (true) {
            System.out.println("1. Record a new Item");
            System.out.println("0. Exit");
            int getMenu = Hack.inputInt(s, 0, 1, "Input the number menu");

            if (getMenu == 0) {
                return null;
            } else {

                while (true) {
                    String name = Hack.inputString(s, "Input name");
                    double value = Hack.inputDouble(s, "Input value");
                    System.out.println("1. Save the Item");
                    System.out.println("2. Skip the Item");
                    System.out.println("0. Exit");
                    int getSubMenu = Hack.inputInt(s, 0, 2, "Input the number menu");
                    if (getSubMenu == 0) return null;
                    else if (getSubMenu == 2) continue;
                    else if (getSubMenu == 1) {
                        if (name != null) {
                            Item newItem = new Item(name, value);
                            return newItem;
                        } else
                            return null;
                    }
                }
            }

        }


    }

    public int getDeleteItem(int count) {
        while (true) {
            System.out.println("\nInput the index of the delete Item");
            System.out.println("0. Exit\n");
            int ask = Hack.inputInt(s, 0, count, "");
            if (ask == 0) return 0;
            else if (ask > 0) {
                return ask;
            }

        }
    }
}
