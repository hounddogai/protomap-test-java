package com.acme.finance.taxops.taxreturn.profile;

/** How screens and exports show a strict tax return override. */
public record StrictTaxReturnOverrideView(
        String code,
        String labelText,
        String entityCode,
        String rate,
        String category,
        String localeText,
        String taxRate,
        String ratio,
        String description,
        String summary,
        String budget,
        String statusLabel) {}
