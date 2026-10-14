package com.acme.finance.taxops.taxreturn.returnpolicy;

public final class ScheduledTaxReturnReviews {
    private ScheduledTaxReturnReviews() {}

    /** Starts a scheduled tax return review in status open. */
    public static ScheduledTaxReturnReview newScheduledTaxReturnReview(String code, String title) {
        return new ScheduledTaxReturnReview(code, title, 0, 0, "", ScheduledTaxReturnReviewStatus.OPEN);
    }
}
