package com.acme.finance.credit.creditline.lineplan;

/** How screens and exports show a credit line batch. */
public record CreditLineBatchView(
        String code,
        String title,
        String label,
        String capacity,
        String threshold,
        String minimumText,
        String valueDate,
        String discount,
        String rate,
        String statusLabel) {}
