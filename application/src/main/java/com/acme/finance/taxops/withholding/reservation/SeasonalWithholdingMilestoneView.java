package com.acme.finance.taxops.withholding.reservation;

/** How screens and exports show a seasonal withholding milestone. */
public record SeasonalWithholdingMilestoneView(
        String codeText,
        String title,
        String approved,
        String startsAtText,
        String counterpartyText,
        String priority,
        String attempts,
        String statusLabel) {}
