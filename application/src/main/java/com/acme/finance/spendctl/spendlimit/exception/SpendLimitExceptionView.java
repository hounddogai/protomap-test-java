package com.acme.finance.spendctl.spendlimit.exception;

/** How screens and exports show a spend limit exception. */
public record SpendLimitExceptionView(
        String code,
        String titleText,
        String quantityText,
        String ceiling,
        String threshold,
        String version,
        String weightText,
        String costCenter,
        String cost,
        String updatedAtText,
        String countryText,
        String statusLabel) {}
