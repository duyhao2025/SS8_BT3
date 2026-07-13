package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Đặt tỷ giá mới
        CurrencyConverter.setRate(25500);

        // Số tiền cần đổi
        int vnd = 1000000;

        // Quy đổi
        double usd = CurrencyConverter.toUSD(vnd);

        // In kết quả
        System.out.println("Ty gia: " + CurrencyConverter.getRate() + " VND/USD");
        System.out.println("So tien VND: " + vnd);
        System.out.println("Quy doi: " + CurrencyConverter.formatUSD(usd));
    }
}
