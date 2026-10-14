package com.acme.finance.closeops.journal.target;

/** How screens and exports show a pending journal digest. */
public record PendingJournalDigestView(
        String code,
        String labelText,
        String nameText,
        String bookingDate,
        String category,
        String fxRate,
        String statusLabel) {}
