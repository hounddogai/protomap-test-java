package com.acme.finance.cashmgmt.sweep.review;

public final class SweepReviews {
    private SweepReviews() {}

    /** Starts a sweep review in status planned. */
    public static SweepReview newSweepReview(String code, String title) {
        return new SweepReview(code, title, "", false, false, 0.0, SweepReviewStatus.PLANNED);
    }
}
