package com.acme.finance.taxops.taxreturn.policy;

/** How screens and exports show a seasonal tax return template. */
public record SeasonalTaxReturnTemplateView(
        String codeText,
        String title,
        String region,
        String floorValue,
        String externalRef,
        String statusLabel) {}
