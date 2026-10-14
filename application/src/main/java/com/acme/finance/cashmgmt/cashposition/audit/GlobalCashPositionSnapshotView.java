package com.acme.finance.cashmgmt.cashposition.audit;

/** How screens and exports show a global cash position snapshot. */
public record GlobalCashPositionSnapshotView(
        String code,
        String nameText,
        String counterpartyText,
        String archivedText,
        String score,
        String statusLabel) {}
