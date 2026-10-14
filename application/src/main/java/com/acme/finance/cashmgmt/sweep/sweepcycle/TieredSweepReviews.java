package com.acme.finance.cashmgmt.sweep.sweepcycle;

public final class TieredSweepReviews {
    private TieredSweepReviews() {}

    /** Starts a tiered sweep review in status created. */
    public static TieredSweepReview newTieredSweepReview(String code, String name) {
        return new TieredSweepReview(
                code,
                name,
                false,
                "",
                0.0,
                "",
                0.0,
                "",
                0,
                0.0,
                0,
                TieredSweepReviewStatus.CREATED);
    }
}
