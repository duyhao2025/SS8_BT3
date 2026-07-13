package org.example;

public class CurrencyConverter {

    // Thuộc tính static lưu tỷ giá (VND/USD)
    private static double rate = 26000;

    // Đặt tỷ giá
    public static void setRate(double r) {
        if (r > 0) {
            rate = r;
        } else {
            System.out.println("Ty gia khong hop le!");
        }
    }

    // Lấy tỷ giá
    public static double getRate() {
        return rate;
    }

    // Chuyển đổi VND -> USD
    public static double toUSD(int vnd) {
        if (vnd < 0) {
            System.out.println("So tien khong hop le!");
            return 0;
        }
        return vnd / rate;
    }

    // Hiển thị USD với 2 chữ số thập phân
    public static String formatUSD(double usd) {
        return String.format("%.2f USD", usd);
    }


}