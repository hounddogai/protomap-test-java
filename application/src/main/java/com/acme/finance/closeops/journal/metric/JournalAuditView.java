package com.acme.finance.closeops.journal.metric;

/** How screens and exports show a journal audit. */
public record JournalAuditView(
        String codeText,
        String title,
        String ledgerCodeText,
        String currency,
        String endsAt,
        String budget,
        String createdAt,
        String statusLabel) {}
