package com.acme.finance.spendctl.receipt.quota;

/** How screens and exports show a primary receipt manifest. */
public record PrimaryReceiptManifestView(
        String code,
        String labelText,
        String checksumText,
        String maximum,
        String country,
        String statusLabel) {}
