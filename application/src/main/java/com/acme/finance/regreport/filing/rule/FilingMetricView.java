package com.acme.finance.regreport.filing.rule;

/** How screens and exports show a filing metric. */
public record FilingMetricView(
        String code,
        String title,
        String fiscalPeriodText,
        String country,
        String revision,
        String checksum,
        String weightText,
        String glAccountText,
        String statusLabel) {}
