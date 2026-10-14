package com.acme.finance.spendctl.spendlimit.budget;

public final class GlobalSpendLimitMetrics {
    private GlobalSpendLimitMetrics() {}

    /** Starts a global spend limit metric in status draft. */
    public static GlobalSpendLimitMetric newGlobalSpendLimitMetric(String code, String label) {
        return new GlobalSpendLimitMetric(
                code,
                label,
                "",
                0,
                "",
                "",
                0.0,
                "",
                0,
                "",
                GlobalSpendLimitMetricStatus.DRAFT);
    }
}
