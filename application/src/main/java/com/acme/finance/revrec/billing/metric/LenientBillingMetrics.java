package com.acme.finance.revrec.billing.metric;

public final class LenientBillingMetrics {
    private LenientBillingMetrics() {}

    /** Starts a lenient billing metric in status new. */
    public static LenientBillingMetric newLenientBillingMetric(String code, String label) {
        return new LenientBillingMetric(code, label, "", false, false, 0, LenientBillingMetricStatus.NEW);
    }
}
