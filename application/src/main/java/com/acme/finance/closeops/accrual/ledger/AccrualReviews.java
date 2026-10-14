package com.acme.finance.closeops.accrual.ledger;

public final class AccrualReviews {
    private AccrualReviews() {}

    /** Starts a accrual review in status created. */
    public static AccrualReview newAccrualReview(String code, String title) {
        return new AccrualReview(code, title, 0.0, 0.0, "", 0.0, AccrualReviewStatus.CREATED);
    }
}
