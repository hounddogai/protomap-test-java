package com.acme.finance.credit.creditline.plan;

/** How screens and exports show a credit line override. */
public record CreditLineOverrideView(
        String code,
        String label,
        String entityCode,
        String ratio,
        String phone,
        String statusLabel) {}
