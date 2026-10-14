package com.acme.finance.spendctl.policybreach.baseline;

/** How screens and exports show a weighted policy breach draft. */
public record WeightedPolicyBreachDraftView(
        String code,
        String nameText,
        String summary,
        String segment,
        String source,
        String createdAt,
        String exposure,
        String bookingDateText,
        String statusLabel) {}
