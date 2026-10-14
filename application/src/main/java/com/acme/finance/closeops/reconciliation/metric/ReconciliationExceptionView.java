package com.acme.finance.closeops.reconciliation.metric;

/** How screens and exports show a reconciliation exception. */
public record ReconciliationExceptionView(
        String codeText,
        String labelText,
        String expiresAt,
        String active,
        String graceDaysText,
        String notesText,
        String checksum,
        String costText,
        String archived,
        String statusLabel) {}
