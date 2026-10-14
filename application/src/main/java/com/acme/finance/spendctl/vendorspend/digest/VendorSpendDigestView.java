package com.acme.finance.spendctl.vendorspend.digest;

/** How screens and exports show a vendor spend digest. */
public record VendorSpendDigestView(
        String codeText,
        String labelText,
        String expiresAt,
        String counterparty,
        String visible,
        String channel,
        String batchSizeText,
        String statusLabel) {}
