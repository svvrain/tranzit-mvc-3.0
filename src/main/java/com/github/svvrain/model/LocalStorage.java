package com.github.svvrain.model;

import java.util.ArrayList;


public class LocalStorage {

    private ArrayList<Item> Nabor = new ArrayList<>();

    {
        Nabor.add(new Item("InitialName1", 111));
        Nabor.add(new Item("InitialName2", 222));
        Nabor.add(new Item("InitialName3", 333));
    }


    public boolean reg(Item item) {
        if (item.getName() == null) {
            return false;
        } else {
            Nabor.add(item);
            return true;
        }

    }


    public boolean delete(int i) {
        if (Nabor.isEmpty()) {
            System.out.println("The Nabor is empty");
            return false;
        } else {
            if (i > 0 && i <= Nabor.size()) {
                Nabor.remove(i - 1);
                System.out.println("You delete the Item with the index = " + i);
                return true;
            } else return false;
        }

    }


    public void show() {
        if (Nabor.isEmpty()) System.out.println("There are not Items in nabor");
        else {
            System.out.println("The Nabor has: ");
            for (int i = 0; i < Nabor.size(); i++) {
                System.out.println((i + 1) + ". " + Nabor.get(i));
            }
        }

    }


    public ArrayList<Item> getNabor() {
        return Nabor;
    }


}
