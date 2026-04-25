package com.stu;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Pattern pat_MatKhau = null;
        Matcher mat;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Vui lòng nhập mật khẩu của bạn: ");
        String mk = scanner.nextLine();
        pat_MatKhau = Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$!%]).{8,}$");
        mat =  pat_MatKhau.matcher(mk);
        if(mat.find())
        {
            System.out.println("Mật khẩu hợp lệ");
        }
        else
        {
            System.out.println("Mật khẩu không hợp lệ");
        }
        

    }
//    [Bài tập] Kiểm tra mật khẩu hợp lệ
    /*
    Ít nhất 8 ký tự
    Có ít nhất một chữ cái viết hoa
    Có ít nhất một chữ cái viết thường
    Có ít nhất một ký tự số
    Có ít nhất một ký tự đặc biệt (ví dụ: @, #, $, !, %)
     */
}