package com.acme.finance.revrec.performanceobligation.claim;

public final class TieredPerformanceObligationReviews {
    private TieredPerformanceObligationReviews() {}

    /** Starts a tiered performance obligation review in status open. */
    public static TieredPerformanceObligationReview newTieredPerformanceObligationReview(String code, String title) {
        return new TieredPerformanceObligationReview(
                code,
                title,
                0.0,
                0,
                "",
                false,
                "",
                "",
                TieredPerformanceObligationReviewStatus.OPEN);
    }
}
