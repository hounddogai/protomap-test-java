package com.acme.finance.fpna.headcountplan.metric;

/** How screens and exports show a pending headcount plan metric. */
public record PendingHeadcountPlanMetricView(
        String codeText,
        String name,
        String externalRef,
        String timezone,
        String reviewer,
        String fiscalPeriod,
        String quantity,
        String statusLabel) {}
