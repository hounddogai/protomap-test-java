package com.acme.finance.credit.rating.metric;

public final class PendingRatingMetrics {
    private PendingRatingMetrics() {}

    /** Starts a pending rating metric in status created. */
    public static PendingRatingMetric newPendingRatingMetric(String code, String name) {
        return new PendingRatingMetric(code, name, 0, false, false, "", PendingRatingMetricStatus.CREATED);
    }
}
