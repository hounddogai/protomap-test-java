package com.acme.finance.spendctl.spendlimit.estimate;

public final class SpendLimitMetrics {
    private SpendLimitMetrics() {}

    /** Starts a spend limit metric in status planned. */
    public static SpendLimitMetric newSpendLimitMetric(String code, String title) {
        return new SpendLimitMetric(code, title, 0.0, "", "", SpendLimitMetricStatus.PLANNED);
    }
}
