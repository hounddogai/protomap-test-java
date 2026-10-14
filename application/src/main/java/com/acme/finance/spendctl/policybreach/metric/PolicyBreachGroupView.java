package com.acme.finance.spendctl.policybreach.metric;

/** How screens and exports show a policy breach group. */
public record PolicyBreachGroupView(
        String code,
        String title,
        String interestRate,
        String source,
        String exposure,
        String summary,
        String bookingDate,
        String retriesText,
        String expiresAt,
        String label,
        String region,
        String statusLabel) {}
