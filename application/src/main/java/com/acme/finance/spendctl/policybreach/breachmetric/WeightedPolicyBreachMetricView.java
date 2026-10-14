package com.acme.finance.spendctl.policybreach.breachmetric;

/** How screens and exports show a weighted policy breach metric. */
public record WeightedPolicyBreachMetricView(
        String code,
        String titleText,
        String active,
        String segmentText,
        String source,
        String weight,
        String invoiceRef,
        String rateText,
        String ownerId,
        String statusLabel) {}
