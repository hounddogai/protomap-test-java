package com.acme.finance.closeops.elimination.quota;

/** How screens and exports show a elimination quota. */
public record EliminationQuotaView(
        String code,
        String name,
        String fiscalPeriod,
        String pinnedText,
        String ledgerCodeText,
        String threshold,
        String exposure,
        String visible,
        String expiresAt,
        String statusLabel) {}
