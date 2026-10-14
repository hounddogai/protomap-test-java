package com.acme.finance.closeops.reconciliation.reconciliationgroup;

/** How screens and exports show a lenient reconciliation rule. */
public record LenientReconciliationRuleView(
        String code,
        String title,
        String source,
        String maximum,
        String approvalLimit,
        String bookingDate,
        String endsAt,
        String updatedAtText,
        String statusLabel) {}
