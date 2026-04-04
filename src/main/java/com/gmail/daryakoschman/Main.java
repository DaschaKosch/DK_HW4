package com.gmail.daryakoschman;

public class Main {
    public static void main(String[] args) {

        // применить несколько арифметических операций ( + , -, * , /) над двумя примитивами типа int
        System.out.println("###Применить несколько арифметических операций ( + , -, * , /) над двумя примитивами типа int###");



        int a = 6;
        int b = 3;



        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a-b));
        System.out.println("a * b = " + (a*b));
        System.out.println("a / b = " + (a/b));

        //применить несколько арифметических операций над int и double в одном выражении
        System.out.println("###Применить несколько арифметических операций над int и double в одном выражении###");

        int x = 20;
        double y = 2.5;

        System.out.println("(x+y-2)*4/6) = " + ((x+y-2)*4/6));

        //применить несколько логических операций ( < , >, >=, <= )

        System.out.println("###Применить  несколько логических операций ( < , >, >=, <= )###");

        System.out.println("x+y > y-x is " + (x+y > y-x));
        System.out.println("x+y >= x is " + (x+y >= x));
        System.out.println("y+y <= x is " + (y+y <= x));
        System.out.println("x+y < x is " + (x+y < x));

        // получить переполнение при арифметической операции
        System.out.println("###Получить переполнение при арифметической операции###");

        int max = 2147483647;
        System.out.println("max * 2 = " + (max * 2));
        System.out.println("max + 1 = " + (max + 1));
        System.out.println("max - max*2 = " + (max - max*2));



    }
}