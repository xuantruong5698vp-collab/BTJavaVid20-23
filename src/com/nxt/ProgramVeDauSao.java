package com.nxt;

public class ProgramVeDauSao {
    public static void main(String[] args) {
        System.out.println("Vẽ hình tam giác bằng dấu *");

        String a = "*";

        for (int i = 0; i < 5; i++) {
            System.out.println(a);
            a = a + "  *";
        }

    }
}
