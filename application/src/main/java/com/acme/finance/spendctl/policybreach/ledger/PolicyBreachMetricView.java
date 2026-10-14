package com.acme.finance.spendctl.policybreach.ledger;

/** How screens and exports show a policy breach metric. */
public record PolicyBreachMetricView(
        String code,
        String title,
        String entityCode,
        String bookingDateText,
        String ratioText,
        String ceiling,
        String rate,
        String contactEmail,
        String statusLabel) {}
