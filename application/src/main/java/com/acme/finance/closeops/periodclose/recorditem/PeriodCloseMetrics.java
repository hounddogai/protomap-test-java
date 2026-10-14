package com.acme.finance.closeops.periodclose.recorditem;

public final class PeriodCloseMetrics {
    private PeriodCloseMetrics() {}

    /** Starts a period close metric in status open. */
    public static PeriodCloseMetric newPeriodCloseMetric(String code, String name) {
        return new PeriodCloseMetric(code, name, 0.0, 0.0, "", "", 0, "", "", PeriodCloseMetricStatus.OPEN);
    }
}
