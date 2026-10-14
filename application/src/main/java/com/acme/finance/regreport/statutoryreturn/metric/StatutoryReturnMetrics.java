package com.acme.finance.regreport.statutoryreturn.metric;

public final class StatutoryReturnMetrics {
    private StatutoryReturnMetrics() {}

    /** Starts a statutory return metric in status created. */
    public static StatutoryReturnMetric newStatutoryReturnMetric(String code, String title) {
        return new StatutoryReturnMetric(code, title, "", 0, false, StatutoryReturnMetricStatus.CREATED);
    }
}
