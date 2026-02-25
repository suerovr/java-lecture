package com.wanted.b_variable.chapt01;

public class Application {
    /* 리터럴이란?
    1. 리터럴은 소스코드에 직접 작성된 "값" 그 자체를 의미한다.
    2. 리터럴은 변수에 저장되기 전 순수한 값을 의미한다.
     */
    public static void main(String[] args) {
        //int -> 자료형
        //ex -> 변수
        //10 -> 리터럴

        // 숫자형 (정수형)
        byte bNum = 10;
        short sNum = 10;
        int ex = 10;
        long l = 10;

//        String str = "";

        //문자형
        char ch = '4';

        //논리형
        boolean bl = true;
        boolean bl2 = false;

        //실수형
        float fl = 3.14f;
        double dl = 3.45;

        //변수의 선언과 초기화
        int number3;
        int number = 10;
        int number2 = 2;

        System.out.println(number);
        System.out.println("첫번째 숫자는:" + number + "입니다.");
    }

}
