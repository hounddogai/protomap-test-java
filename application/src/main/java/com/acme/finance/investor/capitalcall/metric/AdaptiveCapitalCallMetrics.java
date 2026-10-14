package com.acme.finance.investor.capitalcall.metric;

public final class AdaptiveCapitalCallMetrics {
    private AdaptiveCapitalCallMetrics() {}

    /** Starts a adaptive capital call metric in status proposed. */
    public static AdaptiveCapitalCallMetric newAdaptiveCapitalCallMetric(String code, String title) {
        return new AdaptiveCapitalCallMetric(code, title, "", "", "", 0, AdaptiveCapitalCallMetricStatus.PROPOSED);
    }
}
