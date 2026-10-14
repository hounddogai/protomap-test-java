package com.acme.finance.closeops.reconciliation.budget;

/** How screens and exports show a reconciliation summary. */
public record ReconciliationSummaryView(
        String codeText,
        String name,
        String graceDays,
        String counterparty,
        String ledgerCode,
        String active,
        String budget,
        String externalRef,
        String threshold,
        String statusLabel) {}
