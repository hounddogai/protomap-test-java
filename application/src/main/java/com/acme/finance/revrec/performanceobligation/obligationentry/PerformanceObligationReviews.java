package com.acme.finance.revrec.performanceobligation.obligationentry;

public final class PerformanceObligationReviews {
    private PerformanceObligationReviews() {}

    /** Starts a performance obligation review in status idle. */
    public static PerformanceObligationReview newPerformanceObligationReview(String code, String name) {
        return new PerformanceObligationReview(
                code,
                name,
                0,
                0.0,
                0.0,
                "",
                0.0,
                PerformanceObligationReviewStatus.IDLE);
    }
}
