package com.acme.finance.closeops.elimination.draft;

/** How screens and exports show a elimination draft. */
public record EliminationDraftView(
        String code,
        String title,
        String approvalLimit,
        String locale,
        String maximum,
        String priorityText,
        String summary,
        String revision,
        String statusLabel) {}
