package com.acme.finance.leasing.renewal.summary;

/** How screens and exports show a renewal allocation. */
public record RenewalAllocationView(
        String codeText,
        String titleText,
        String categoryText,
        String expiresAt,
        String counterparty,
        String countryText,
        String statusLabel) {}
