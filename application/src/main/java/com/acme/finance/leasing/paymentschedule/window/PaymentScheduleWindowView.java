package com.acme.finance.leasing.paymentschedule.window;

/** How screens and exports show a payment schedule window. */
public record PaymentScheduleWindowView(
        String code,
        String name,
        String fiscalPeriod,
        String minimumText,
        String approved,
        String archived,
        String createdAt,
        String statusLabel) {}
