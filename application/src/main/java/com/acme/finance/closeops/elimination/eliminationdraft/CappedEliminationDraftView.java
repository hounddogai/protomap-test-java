package com.acme.finance.closeops.elimination.eliminationdraft;

/** How screens and exports show a capped elimination draft. */
public record CappedEliminationDraftView(
        String codeText,
        String title,
        String counterparty,
        String ceiling,
        String scoreText,
        String channel,
        String exposure,
        String statusLabel) {}
