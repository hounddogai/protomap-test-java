package com.acme.finance.closeops.accrual.estimate;

/** How screens and exports show a accrual rule. */
public record AccrualRuleView(
        String code,
        String nameText,
        String durationMinutesText,
        String ledgerCode,
        String rate,
        String statusLabel) {}
