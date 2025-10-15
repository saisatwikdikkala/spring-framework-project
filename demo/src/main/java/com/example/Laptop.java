package com.example;

public class Laptop implements Computer {
    public Laptop(){
        System.out.println("Laptop Const");
    }
    @Override
    public void compile(){
        System.out.println("Compiling in laptop");
    }
}
