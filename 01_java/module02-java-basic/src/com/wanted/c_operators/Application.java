package com.wanted.c_operators;

import java.sql.SQLOutput;

public class Application {

    public static void main(String[] args) {
        int a = 10;
        int b = 3;
        // 연산자 테스트 데이터
        // 문자열 연산은 문자열 합치기에 특히 유의한다.
        // 산술연산
        // +, -, x, % , /
        System.out.println("덧셈 :"+ (a + b));
        System.out.println("나눗셈 :");
        System.out.println("나머지 :");
        //비교 연산
        // 두 값을 비교하여 참(true), 거짓(False)를 반환하는 연사자
        // ==, !=, <, ?  <=, >=

        boolean isGreator = a>b;
        System.out.println("isGreator = " + isGreator);

        //논리 연산
        // 하나 이상의 " 조건을 결합"하여 최종적인 참, 거짓을 평가한다.
        // &&(논리and), ||(논리 OR),  !(논리 NOT)

        boolean isTrue = true;
        boolean isFalse = true;

        System.out.println("둘 다 참인가? :"+ (isTrue && isFalse)); // 거짓인것을 앞에 두면 빠름
        System.out.println("둘 중 하나가 거짓인가 :"+ (isTrue || isFalse)); // 참인것을 앞에 두면 빠름
        System.out.println("NOT은 너가 거짓이라는 걸 부정한다. :"+ !isFalse);

        // 증강 연산
        // 변수의 값을 1씩 증가 시키거나 감소시키는 연산자
        // ++(증가), --(감소) 전위/후위 연산

        int age = 20;
        System.out.println("age = " +(++age));
        System.out.println("age = " +(age++));
        System.out.println("age = " + age);


    }
}
