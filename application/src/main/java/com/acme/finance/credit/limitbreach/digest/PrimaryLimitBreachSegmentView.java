package com.acme.finance.credit.limitbreach.digest;

/** How screens and exports show a primary limit breach segment. */
public record PrimaryLimitBreachSegmentView(
        String codeText,
        String nameText,
        String fiscalPeriod,
        String createdAt,
        String sequence,
        String statusLabel) {}
