package com.acme.finance.credit.rating.request;

/** How screens and exports show a batched rating adjustment. */
public record BatchedRatingAdjustmentView(
        String code,
        String name,
        String windowDaysText,
        String ceiling,
        String timezone,
        String interestRate,
        String discount,
        String valueDateText,
        String active,
        String statusLabel) {}
