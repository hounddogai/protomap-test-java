package com.acme.finance.credit.rating.batch;

public final class RatingMetrics {
    private RatingMetrics() {}

    /** Starts a rating metric in status proposed. */
    public static RatingMetric newRatingMetric(String code, String name) {
        return new RatingMetric(code, name, 0, 0, 0.0, "", 0.0, 0, 0, false, false, RatingMetricStatus.PROPOSED);
    }
}
