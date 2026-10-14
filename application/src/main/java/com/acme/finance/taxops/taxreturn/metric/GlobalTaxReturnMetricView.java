package com.acme.finance.taxops.taxreturn.metric;

/** How screens and exports show a global tax return metric. */
public record GlobalTaxReturnMetricView(
        String codeText,
        String labelText,
        String score,
        String limit,
        String budget,
        String externalRef,
        String quantity,
        String sequenceText,
        String statusLabel) {}
