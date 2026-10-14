package com.acme.finance.spendctl.receipt.review;

public final class PrimaryReceiptReviews {
    private PrimaryReceiptReviews() {}

    /** Starts a primary receipt review in status requested. */
    public static PrimaryReceiptReview newPrimaryReceiptReview(String code, String label) {
        return new PrimaryReceiptReview(code, label, "", "", 0, "", PrimaryReceiptReviewStatus.REQUESTED);
    }
}
