package com.acme.finance.closeops.journal.forecast;

/** How screens and exports show a default journal bundle. */
public record DefaultJournalBundleView(
        String code,
        String titleText,
        String interestRate,
        String archivedText,
        String amount,
        String budgetText,
        String labelText,
        String invoiceRefText,
        String statusLabel) {}
