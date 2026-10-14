package com.acme.finance.taxops.withholding.review;

/** How screens and exports show a global withholding digest. */
public record GlobalWithholdingDigestView(
        String code,
        String title,
        String minimum,
        String fiscalPeriod,
        String active,
        String statusLabel) {}
