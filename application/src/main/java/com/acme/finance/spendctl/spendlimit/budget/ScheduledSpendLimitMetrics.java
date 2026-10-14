package com.acme.finance.spendctl.spendlimit.budget;

public final class ScheduledSpendLimitMetrics {
    private ScheduledSpendLimitMetrics() {}

    /** Starts a scheduled spend limit metric in status requested. */
    public static ScheduledSpendLimitMetric newScheduledSpendLimitMetric(String code, String title) {
        return new ScheduledSpendLimitMetric(code, title, 0.0, 0.0, 0, 0, ScheduledSpendLimitMetricStatus.REQUESTED);
    }
}
