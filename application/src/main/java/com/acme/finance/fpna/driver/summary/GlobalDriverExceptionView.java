package com.acme.finance.fpna.driver.summary;

/** How screens and exports show a global driver exception. */
public record GlobalDriverExceptionView(
        String code,
        String title,
        String fxRate,
        String notes,
        String summary,
        String cost,
        String country,
        String counterpartyText,
        String discount,
        String statusLabel) {}
