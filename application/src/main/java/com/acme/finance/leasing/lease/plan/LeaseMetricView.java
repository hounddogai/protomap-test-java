package com.acme.finance.leasing.lease.plan;

/** How screens and exports show a lease metric. */
public record LeaseMetricView(
        String codeText,
        String titleText,
        String discountText,
        String counterparty,
        String amountText,
        String thresholdText,
        String score,
        String statusLabel) {}
