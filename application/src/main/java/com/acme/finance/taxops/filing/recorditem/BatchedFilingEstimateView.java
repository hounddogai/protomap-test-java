package com.acme.finance.taxops.filing.recorditem;

/** How screens and exports show a batched filing estimate. */
public record BatchedFilingEstimateView(
        String code,
        String title,
        String localeText,
        String channel,
        String labelText,
        String quantity,
        String statusLabel) {}
