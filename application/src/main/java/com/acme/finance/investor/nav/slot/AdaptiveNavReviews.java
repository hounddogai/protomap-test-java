package com.acme.finance.investor.nav.slot;

public final class AdaptiveNavReviews {
    private AdaptiveNavReviews() {}

    /** Starts a adaptive nav review in status created. */
    public static AdaptiveNavReview newAdaptiveNavReview(String code, String label) {
        return new AdaptiveNavReview(code, label, "", 0, 0, AdaptiveNavReviewStatus.CREATED);
    }
}
