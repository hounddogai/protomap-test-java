package com.acme.finance.closeops.journal.preference;

/** How screens and exports show a journal assignment. */
public record JournalAssignmentView(
        String code,
        String titleText,
        String discount,
        String visibleText,
        String name,
        String endsAtText,
        String budgetText,
        String fxRateText,
        String statusLabel) {}
