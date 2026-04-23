package com.stu;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
        System.out.println("Vui lòng nhập email của bạn:");
        String email = scanner.nextLine();

        // Loại bỏ khoảng trắng ỏ 2 bên
        email = email.trim();
        System.out.println(email);

        Pattern pt;
        Matcher mt;

            pt = Pattern.compile("^[a-z][a-z0-9._]+@[a-z0-9]+\\.[a-z]{2,6}$");
            mt = pt.matcher(email);

            if(mt.find())
            {
                System.out.println("Email hợp lệ");
            }
            else
            {
                System.out.println("Email không hợp lệ");
            }
    }
}