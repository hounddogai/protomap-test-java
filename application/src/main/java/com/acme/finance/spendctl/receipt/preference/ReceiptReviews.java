package com.acme.finance.spendctl.receipt.preference;

public final class ReceiptReviews {
    private ReceiptReviews() {}

    /** Starts a receipt review in status requested. */
    public static ReceiptReview newReceiptReview(String code, String title) {
        return new ReceiptReview(code, title, 0, 0, "", 0.0, 0.0, ReceiptReviewStatus.REQUESTED);
    }
}
