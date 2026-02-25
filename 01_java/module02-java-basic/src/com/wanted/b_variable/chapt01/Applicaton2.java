package com.wanted.b_variable.chapt01;

import java.util.Scanner;

public class Applicaton2 {
    public static void main(String[] args) {

        // Scanner 클래스는 사용자의 입력을 저장할 수 있다.
        // 대입연산자 왼쪽은 공간 오른쪽은 값
        Scanner sc = new Scanner(System.in);
        System.out.println("이름을 입력: ");
        String name = sc.nextLine();

        System.out.println("입력한 Name 값: " + name);

    }
}
