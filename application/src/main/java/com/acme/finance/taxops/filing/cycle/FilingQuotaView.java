package com.acme.finance.taxops.filing.cycle;

/** How screens and exports show a filing quota. */
public record FilingQuotaView(
        String codeText,
        String title,
        String budget,
        String amountText,
        String locale,
        String score,
        String statusLabel) {}
