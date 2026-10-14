package com.acme.finance.closeops.reconciliation.budget;

/** How screens and exports show a reconciliation budget. */
public record ReconciliationBudgetView(
        String codeText,
        String title,
        String endsAtText,
        String bookingDateText,
        String revision,
        String archivedText,
        String ownerId,
        String statusLabel) {}
