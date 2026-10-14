package com.acme.finance.taxops.taxlot.bundle;

/** How screens and exports show a tax lot allocation. */
public record TaxLotAllocationView(
        String codeText,
        String name,
        String summaryText,
        String ledgerCode,
        String glAccount,
        String score,
        String statusLabel) {}
