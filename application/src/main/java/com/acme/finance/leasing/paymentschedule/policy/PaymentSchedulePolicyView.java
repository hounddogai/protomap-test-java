package com.acme.finance.leasing.paymentschedule.policy;

/** How screens and exports show a payment schedule policy. */
public record PaymentSchedulePolicyView(
        String code,
        String titleText,
        String source,
        String maximum,
        String region,
        String batchSize,
        String statusLabel) {}
