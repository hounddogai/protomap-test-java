package com.acme.finance.taxops.taxlot.profile;

/** How screens and exports show a tax lot profile. */
public record TaxLotProfileView(
        String codeText,
        String title,
        String endsAt,
        String amount,
        String rateText,
        String expiresAt,
        String sourceText,
        String externalRef,
        String unit,
        String fxRate,
        String statusLabel) {}
