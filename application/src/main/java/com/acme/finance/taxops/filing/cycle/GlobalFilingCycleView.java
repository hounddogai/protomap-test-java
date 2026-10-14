package com.acme.finance.taxops.filing.cycle;

/** How screens and exports show a global filing cycle. */
public record GlobalFilingCycleView(
        String code,
        String name,
        String interestRate,
        String timezone,
        String createdAt,
        String attempts,
        String margin,
        String statusLabel) {}
