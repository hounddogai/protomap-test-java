package com.acme.finance.revrec.deferral.review;

public final class DeferralReviews {
    private DeferralReviews() {}

    /** Starts a deferral review in status proposed. */
    public static DeferralReview newDeferralReview(String code, String name) {
        return new DeferralReview(code, name, false, "", 0.0, 0, false, 0.0, "", 0, DeferralReviewStatus.PROPOSED);
    }
}
