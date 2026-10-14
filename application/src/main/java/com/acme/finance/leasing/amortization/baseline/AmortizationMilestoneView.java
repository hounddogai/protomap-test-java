package com.acme.finance.leasing.amortization.baseline;

/** How screens and exports show a amortization milestone. */
public record AmortizationMilestoneView(
        String codeText,
        String labelText,
        String quantityText,
        String updatedAtText,
        String approvalLimitText,
        String revision,
        String expiresAtText,
        String categoryText,
        String limit,
        String startsAt,
        String statusLabel) {}
