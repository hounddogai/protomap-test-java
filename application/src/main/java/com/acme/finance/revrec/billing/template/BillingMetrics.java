package com.acme.finance.revrec.billing.template;

public final class BillingMetrics {
    private BillingMetrics() {}

    /** Starts a billing metric in status new. */
    public static BillingMetric newBillingMetric(String code, String title) {
        return new BillingMetric(code, title, "", "", 0.0, BillingMetricStatus.NEW);
    }
}
