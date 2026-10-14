package com.acme.finance.credit.exposure.segment;

/** How screens and exports show a default exposure budget. */
public record DefaultExposureBudgetView(
        String code,
        String name,
        String budget,
        String timezone,
        String createdAt,
        String retriesText,
        String minimum,
        String statusLabel) {}
