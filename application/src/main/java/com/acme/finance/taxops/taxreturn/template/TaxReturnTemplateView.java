package com.acme.finance.taxops.taxreturn.template;

/** How screens and exports show a tax return template. */
public record TaxReturnTemplateView(
        String code,
        String titleText,
        String version,
        String sequence,
        String costCenterText,
        String currency,
        String statusLabel) {}
