package com.acme.finance.spendctl.policybreach.ledger;

/** How screens and exports show a policy breach adjustment. */
public record PolicyBreachAdjustmentView(
        String code,
        String nameText,
        String updatedAt,
        String score,
        String tenorDaysText,
        String sequence,
        String statusLabel) {}
