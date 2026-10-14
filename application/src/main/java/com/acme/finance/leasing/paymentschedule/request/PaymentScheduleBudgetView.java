package com.acme.finance.leasing.paymentschedule.request;

/** How screens and exports show a payment schedule budget. */
public record PaymentScheduleBudgetView(
        String code,
        String title,
        String entityCodeText,
        String segment,
        String endsAt,
        String interestRate,
        String region,
        String quantity,
        String labelText,
        String revisionText,
        String statusLabel) {}
