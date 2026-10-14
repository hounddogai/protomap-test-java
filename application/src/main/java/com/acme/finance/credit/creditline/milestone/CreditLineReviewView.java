package com.acme.finance.credit.creditline.milestone;

/** How screens and exports show a credit line review. */
public record CreditLineReviewView(
        String code,
        String name,
        String quantity,
        String limit,
        String minimumText,
        String startsAt,
        String entityCodeText,
        String statusLabel) {}
