package com.acme.finance.fpna.driver.proposal;

/** How screens and exports show a tiered driver window. */
public record TieredDriverWindowView(
        String codeText,
        String name,
        String country,
        String windowDays,
        String budget,
        String maximum,
        String endsAt,
        String approvalLimit,
        String categoryText,
        String unit,
        String revision,
        String statusLabel) {}
