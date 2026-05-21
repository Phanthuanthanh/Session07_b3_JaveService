package com.example.b3.service;

import com.example.b3.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class FintechService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công " + amount + " VNĐ";
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản thành công " + amount + " VNĐ tới " + toUser;
    }

    public String getBalance() {
        return "Số dư hiện tại là: 15,000,000 VNĐ";
    }
}