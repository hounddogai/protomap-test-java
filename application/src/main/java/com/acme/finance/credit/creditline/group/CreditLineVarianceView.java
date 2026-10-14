package com.acme.finance.credit.creditline.group;

/** How screens and exports show a credit line variance. */
public record CreditLineVarianceView(
        String code,
        String name,
        String entityCodeText,
        String unit,
        String graceDays,
        String tenorDays,
        String interestRate,
        String statusLabel) {}
