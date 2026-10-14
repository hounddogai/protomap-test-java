package com.acme.finance.revrec.billing.segment;

/** How screens and exports show a billing ledger. */
public record BillingLedgerView(
        String code,
        String labelText,
        String floorValueText,
        String visible,
        String expiresAtText,
        String interestRate,
        String categoryText,
        String statusLabel) {}
