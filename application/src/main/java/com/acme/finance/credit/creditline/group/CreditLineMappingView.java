package com.acme.finance.credit.creditline.group;

/** How screens and exports show a credit line mapping. */
public record CreditLineMappingView(
        String code,
        String title,
        String description,
        String interestRateText,
        String endsAtText,
        String entityCodeText,
        String tenorDays,
        String statusLabel) {}
