package com.acme.finance.credit.creditline.milestone;

public final class CreditLineReviews {
    private CreditLineReviews() {}

    /** Starts a credit line review in status requested. */
    public static CreditLineReview newCreditLineReview(String code, String name) {
        return new CreditLineReview(code, name, 0, 0, 0.0, 0, "", CreditLineReviewStatus.REQUESTED);
    }
}
