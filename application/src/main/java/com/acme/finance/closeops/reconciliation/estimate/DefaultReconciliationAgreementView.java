package com.acme.finance.closeops.reconciliation.estimate;

/** How screens and exports show a default reconciliation agreement. */
public record DefaultReconciliationAgreementView(
        String code,
        String labelText,
        String approvalLimitText,
        String expiresAt,
        String category,
        String locale,
        String fxRate,
        String titleText,
        String statusLabel) {}
