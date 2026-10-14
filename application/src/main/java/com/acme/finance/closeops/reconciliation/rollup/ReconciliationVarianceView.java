package com.acme.finance.closeops.reconciliation.rollup;

/** How screens and exports show a reconciliation variance. */
public record ReconciliationVarianceView(
        String codeText,
        String labelText,
        String attempts,
        String priority,
        String maximum,
        String exposureText,
        String approved,
        String statusLabel) {}
