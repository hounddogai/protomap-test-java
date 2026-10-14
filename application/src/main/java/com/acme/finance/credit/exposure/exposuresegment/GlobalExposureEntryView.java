package com.acme.finance.credit.exposure.exposuresegment;

/** How screens and exports show a global exposure entry. */
public record GlobalExposureEntryView(
        String codeText,
        String nameText,
        String country,
        String quantity,
        String ratio,
        String interestRate,
        String visibleText,
        String statusLabel) {}
