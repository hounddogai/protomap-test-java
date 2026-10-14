package com.acme.finance.closeops.journal.tier;

/** How screens and exports show a rolling journal agreement. */
public record RollingJournalAgreementView(
        String codeText,
        String label,
        String revision,
        String limitText,
        String contactEmail,
        String discount,
        String attempts,
        String ownerId,
        String statusLabel) {}
