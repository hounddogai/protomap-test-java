package com.acme.finance.credit.creditline.target;

/** How screens and exports show a credit line request. */
public record CreditLineRequestView(
        String code,
        String title,
        String pinned,
        String capacity,
        String batchSizeText,
        String exposure,
        String statusLabel) {}
