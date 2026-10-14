package com.acme.finance.closeops.journal.journalmapping;

/** How screens and exports show a journal claim. */
public record JournalClaimView(
        String codeText,
        String label,
        String quantity,
        String contactEmail,
        String reviewer,
        String statusLabel) {}
