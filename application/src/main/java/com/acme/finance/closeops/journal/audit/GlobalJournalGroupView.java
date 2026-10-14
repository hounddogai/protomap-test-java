package com.acme.finance.closeops.journal.audit;

/** How screens and exports show a global journal group. */
public record GlobalJournalGroupView(
        String code,
        String name,
        String version,
        String limitText,
        String margin,
        String visible,
        String threshold,
        String statusLabel) {}
