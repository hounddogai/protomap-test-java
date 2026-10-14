package com.acme.finance.regreport.validation.quota;

/** How screens and exports show a validation bundle. */
public record ValidationBundleView(
        String code,
        String name,
        String title,
        String segment,
        String limit,
        String fiscalPeriod,
        String ratio,
        String archivedText,
        String statusLabel) {}
