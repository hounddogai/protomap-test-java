package com.acme.finance.leasing.amortization.reservation;

/** How screens and exports show a tiered amortization audit. */
public record TieredAmortizationAuditView(
        String codeText,
        String titleText,
        String interestRateText,
        String quantityText,
        String discount,
        String activeText,
        String statusLabel) {}
