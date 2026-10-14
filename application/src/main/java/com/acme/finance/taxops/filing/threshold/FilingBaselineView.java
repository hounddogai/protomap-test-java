package com.acme.finance.taxops.filing.threshold;

/** How screens and exports show a filing baseline. */
public record FilingBaselineView(
        String codeText,
        String titleText,
        String interestRateText,
        String segment,
        String revision,
        String limit,
        String currencyText,
        String amount,
        String statusLabel) {}
