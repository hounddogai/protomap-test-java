package com.acme.finance.regreport.validation.validationtemplate;

/** How screens and exports show a weighted validation metric. */
public record WeightedValidationMetricView(
        String code,
        String name,
        String fiscalPeriodText,
        String startsAt,
        String unitText,
        String counterpartyText,
        String attempts,
        String statusLabel) {}
