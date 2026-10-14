package com.acme.finance.credit.limitbreach.review;

public final class LimitBreachReviews {
    private LimitBreachReviews() {}

    /** Starts a limit breach review in status open. */
    public static LimitBreachReview newLimitBreachReview(String code, String label) {
        return new LimitBreachReview(code, label, "", 0, 0.0, "", "", 0, LimitBreachReviewStatus.OPEN);
    }
}
