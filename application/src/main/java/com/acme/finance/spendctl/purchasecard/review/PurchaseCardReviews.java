package com.acme.finance.spendctl.purchasecard.review;

public final class PurchaseCardReviews {
    private PurchaseCardReviews() {}

    /** Starts a purchase card review in status new. */
    public static PurchaseCardReview newPurchaseCardReview(String code, String name) {
        return new PurchaseCardReview(code, name, "", 0.0, 0, "", 0.0, "", PurchaseCardReviewStatus.NEW);
    }
}
