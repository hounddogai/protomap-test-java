package com.acme.finance.revrec.contract.rollup;

/** How screens and exports show a contract summary. */
public record ContractSummaryView(
        String code,
        String title,
        String fxRateText,
        String ownerIdText,
        String expiresAt,
        String startsAt,
        String statusLabel) {}
