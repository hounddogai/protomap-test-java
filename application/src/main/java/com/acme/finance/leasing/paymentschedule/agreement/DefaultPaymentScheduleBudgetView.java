package com.acme.finance.leasing.paymentschedule.agreement;

/** How screens and exports show a default payment schedule budget. */
public record DefaultPaymentScheduleBudgetView(
        String codeText,
        String name,
        String unit,
        String exposure,
        String amount,
        String source,
        String createdAt,
        String statusLabel) {}
