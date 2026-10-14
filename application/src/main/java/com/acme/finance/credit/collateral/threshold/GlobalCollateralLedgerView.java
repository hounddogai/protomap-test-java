package com.acme.finance.credit.collateral.threshold;

/** How screens and exports show a global collateral ledger. */
public record GlobalCollateralLedgerView(
        String codeText,
        String name,
        String startsAt,
        String archived,
        String ledgerCode,
        String channel,
        String limit,
        String country,
        String minimumText,
        String windowDays,
        String statusLabel) {}
