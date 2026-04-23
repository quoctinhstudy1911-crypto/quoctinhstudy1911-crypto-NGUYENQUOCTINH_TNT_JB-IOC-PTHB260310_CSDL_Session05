package com.stu;

public class Main {
    public static void main(String[] args) {
        //[Bài tập] So sánh hiệu suất giữa String, StringBuilder và StringBuffer


        long startTime = System.currentTimeMillis();
        String kt = "Hello";
        for (int i = 0; i < 100000; i++) {
            kt = kt.concat("Word");
        }
       long endtime =  System.currentTimeMillis();
        System.out.println("Thời gian chạy của string: "+ (endtime-startTime) + "ms");

        long startTime1 = System.currentTimeMillis();
        StringBuilder kt1 = new StringBuilder("Hello");
        for (int i = 0; i < 100000; i++) {
            kt1 = kt1.append("Word");
        }
        long endtime1 =  System.currentTimeMillis();
        System.out.println("Thời gian chạy của StringBuilder : "+ (endtime1-startTime1) + "ms");

        long startTime2 = System.currentTimeMillis();
        StringBuffer kt2 = new StringBuffer("Hello");
        for (int i = 0; i < 100000; i++) {
            kt2 = kt2.append("Word");
        }
        long endtime2 =  System.currentTimeMillis();
        System.out.println("Thời gian chạy của StringBuffer : "+ (endtime2-startTime2) + "ms");

// String: Chậm nhất do tính bất biến (Immutable), phải tạo đối tượng mới và sao chép dữ liệu liên tục khi nối chuỗi.

// StringBuilder: Nhanh nhất vì cho phép thay đổi trực tiếp trên mảng ký tự và không tốn chi phí đồng bộ hóa (Non-synchronized).

// StringBuffer: Tốc độ nhanh (tương tự StringBuilder) nhưng chậm hơn một chút do phải đảm bảo an toàn đa luồng (Thread-safe).
    }
}