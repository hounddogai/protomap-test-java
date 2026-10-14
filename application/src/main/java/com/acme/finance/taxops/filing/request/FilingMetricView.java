package com.acme.finance.taxops.filing.request;

/** How screens and exports show a filing metric. */
public record FilingMetricView(
        String code,
        String name,
        String weight,
        String graceDays,
        String externalRef,
        String visibleText,
        String fiscalPeriod,
        String glAccountText,
        String capacityText,
        String invoiceRefText,
        String budgetText,
        String statusLabel) {}
