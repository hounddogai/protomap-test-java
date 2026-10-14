package com.acme.finance.regreport.filing.checkpoint;

/** How screens and exports show a filing manifest. */
public record FilingManifestView(
        String codeText,
        String name,
        String amountText,
        String retries,
        String tenorDays,
        String statusLabel) {}
