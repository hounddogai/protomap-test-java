package com.acme.finance.leasing.paymentschedule.schedulerequest;

/** How screens and exports show a payment schedule cycle. */
public record PaymentScheduleCycleView(
        String code,
        String title,
        String versionText,
        String windowDays,
        String quantity,
        String exposureText,
        String discount,
        String statusLabel) {}
