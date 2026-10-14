package com.acme.finance.investor.distribution.review;

public final class StrictDistributionReviews {
    private StrictDistributionReviews() {}

    /** Starts a strict distribution review in status new. */
    public static StrictDistributionReview newStrictDistributionReview(String code, String label) {
        return new StrictDistributionReview(code, label, 0, 0, "", "", StrictDistributionReviewStatus.NEW);
    }
}
