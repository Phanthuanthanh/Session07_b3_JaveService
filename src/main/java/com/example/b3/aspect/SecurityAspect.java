package com.example.b3.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Around("@annotation(com.example.b3.annotation.RequiresOTP)")
    public Object verifyOtpAspect(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String otp = null;

        for (int i = args.length - 1; i >= 0; i--) {
            if (args[i] instanceof String) {
                otp = (String) args[i];
                break;
            }
        }

        if (otp == null || otp.trim().isEmpty()) {
            throw new RuntimeException("Bắt buộc phải nhập mã OTP");
        }

        if (!"9999".equals(otp)) {
            throw new RuntimeException("Sai mã OTP. Giao dịch bị hủy.");
        }

        return joinPoint.proceed();
    }
}