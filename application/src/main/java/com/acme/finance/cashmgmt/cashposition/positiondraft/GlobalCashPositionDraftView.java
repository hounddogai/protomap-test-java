package com.acme.finance.cashmgmt.cashposition.positiondraft;

/** How screens and exports show a global cash position draft. */
public record GlobalCashPositionDraftView(
        String codeText,
        String label,
        String description,
        String startsAt,
        String glAccount,
        String segmentText,
        String ratioText,
        String entityCode,
        String limit,
        String pinned,
        String category,
        String statusLabel) {}
