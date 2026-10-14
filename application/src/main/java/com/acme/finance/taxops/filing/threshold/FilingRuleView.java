package com.acme.finance.taxops.filing.threshold;

/** How screens and exports show a filing rule. */
public record FilingRuleView(
        String code,
        String labelText,
        String exposureText,
        String cost,
        String counterparty,
        String statusLabel) {}
