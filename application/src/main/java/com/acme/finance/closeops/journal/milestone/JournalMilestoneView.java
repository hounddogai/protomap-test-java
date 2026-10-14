package com.acme.finance.closeops.journal.milestone;

/** How screens and exports show a journal milestone. */
public record JournalMilestoneView(
        String code,
        String name,
        String description,
        String amount,
        String approvalLimit,
        String statusLabel) {}
