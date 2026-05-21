package com.example.b3.controller;

import com.example.b3.service.FintechService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransactionController {

    @Autowired
    private FintechService fintechService;

    @GetMapping("/api/withdraw")
    public String apiWithdraw(@RequestParam double amount, @RequestParam(defaultValue = "") String otp) {
        try {
            return fintechService.withdraw(amount, otp);
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/api/transfer")
    public String apiTransfer(@RequestParam String toUser, @RequestParam double amount, @RequestParam(defaultValue = "") String otp) {
        try {
            return fintechService.transfer(toUser, amount, otp);
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/api/balance")
    public String apiBalance() {
        return fintechService.getBalance();
    }
}