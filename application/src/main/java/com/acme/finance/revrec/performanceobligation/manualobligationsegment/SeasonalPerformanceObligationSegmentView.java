package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

/** How screens and exports show a seasonal performance obligation segment. */
public record SeasonalPerformanceObligationSegmentView(
        String codeText,
        String label,
        String startsAt,
        String region,
        String pinned,
        String externalRef,
        String fiscalPeriod,
        String minimumText,
        String statusLabel) {}
