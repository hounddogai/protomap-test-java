package com.acme.finance.credit.limitbreach.estimate;

/** How screens and exports show a default limit breach quota. */
public record DefaultLimitBreachQuotaView(
        String codeText,
        String title,
        String score,
        String interestRate,
        String quantityText,
        String ceilingText,
        String durationMinutes,
        String startsAt,
        String description,
        String statusLabel) {}
