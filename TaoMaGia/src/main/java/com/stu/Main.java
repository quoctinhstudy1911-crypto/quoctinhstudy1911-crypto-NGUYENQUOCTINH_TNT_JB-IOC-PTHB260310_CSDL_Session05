package com.stu;


import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {


        Scanner scanner  = new Scanner(System.in);
        int n=0;

        do
        {
            try {
                System.out.println("Vui lòng nhập giá trị n theo yêu cầu: ");
                n = scanner.nextInt();

            } catch (InputMismatchException e)
            {
                System.out.println("Lỗi: Bạn vừa nhập 1 số không phải số int");
                scanner.next();
                n=0;
            }

        }while ( n<1 || n>1000);

        long startTime = System.nanoTime();
        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9]).{" + n + "}$";
        Pattern pattern = Pattern.compile(regex);

        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#$";
        Random rand = new Random();
        String result = "";

        while (true) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                int index = rand.nextInt(characters.length());
                sb.append(characters.charAt(index));
            }

            result = sb.toString();
            if (n < 3)
            {
                System.out.println("Vì số 1 2 không thể khớp với regex ");
                break;
            }
            Matcher matcher = pattern.matcher(result);

            if (matcher.matches()) {
                break;
            }
        }

        if(n>2)
        System.out.println("Chuỗi ngẫu nhiên hợp lệ: " + result);

        long endTime = System.nanoTime();
        long duration = (endTime - startTime);
        System.out.println("Thời gian thực hiện: " + duration / 1_000_000.0 + " ms");

    }
        //    Trả về một chuỗi ngẫu nhiên có độ dài đúng bằng n, chứa chữ cái in hoa, chữ cái in thường và số.
}