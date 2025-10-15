package com.example;


public class Dev {

    private Computer com;
    private int age ;
    public Dev(){
        System.out.println("Dev Const");
    }

    public Dev(int age) {
        this.age = age;
        System.out.println("Param Dev Const");
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void build(){

        System.out.println("Working on awesomoe project");
       // laptop.compile();
       com.compile();
    }

    public Computer getCom() {
        return com;
    }

    public void setCom(Computer com) {
        this.com = com;
    }

    // public Computer getLaptop() {
    //     return laptop;
    // }

    // public void setLaptop(Computer laptop) {
    //     this.laptop = laptop;
    // }

    // public Dev(Computer laptop) {
    //     this.laptop = laptop;
    //     System.out.println("lap Dev1 Const");
    // }
    
    
}
