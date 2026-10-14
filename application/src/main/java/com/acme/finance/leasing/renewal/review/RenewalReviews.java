package com.acme.finance.leasing.renewal.review;

public final class RenewalReviews {
    private RenewalReviews() {}

    /** Starts a renewal review in status idle. */
    public static RenewalReview newRenewalReview(String code, String title) {
        return new RenewalReview(code, title, 0, "", 0, 0.0, 0.0, "", false, 0, false, RenewalReviewStatus.IDLE);
    }
}
