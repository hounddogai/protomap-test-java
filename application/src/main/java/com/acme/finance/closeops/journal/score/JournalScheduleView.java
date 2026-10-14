package com.acme.finance.closeops.journal.score;

/** How screens and exports show a journal schedule. */
public record JournalScheduleView(
        String codeText,
        String labelText,
        String country,
        String glAccountText,
        String pinnedText,
        String quantityText,
        String statusLabel) {}
