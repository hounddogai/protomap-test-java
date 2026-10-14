package com.acme.finance.revrec.billing.slot;

/** How screens and exports show a billing slot. */
public record BillingSlotView(
        String code,
        String label,
        String region,
        String ledgerCodeText,
        String locale,
        String reviewer,
        String summary,
        String valueDate,
        String retries,
        String taxRate,
        String statusLabel) {}
