package com.acme.finance.spendctl.receipt.request;

/** How screens and exports show a regional receipt rule. */
public record RegionalReceiptRuleView(
        String code,
        String titleText,
        String cost,
        String attempts,
        String updatedAt,
        String capacityText,
        String version,
        String weightText,
        String statusLabel) {}
