package com.acme.finance.closeops.journal.baseline;

/** How screens and exports show a strict journal claim. */
public record StrictJournalClaimView(
        String codeText,
        String name,
        String approved,
        String ratioText,
        String glAccount,
        String valueDateText,
        String statusLabel) {}
