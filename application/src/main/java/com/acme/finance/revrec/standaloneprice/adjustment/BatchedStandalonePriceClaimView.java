package com.acme.finance.revrec.standaloneprice.adjustment;

/** How screens and exports show a batched standalone price claim. */
public record BatchedStandalonePriceClaimView(
        String code,
        String title,
        String description,
        String counterpartyText,
        String reviewer,
        String graceDays,
        String statusLabel) {}
