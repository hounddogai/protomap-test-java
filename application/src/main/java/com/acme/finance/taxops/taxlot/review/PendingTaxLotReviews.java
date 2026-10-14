package com.acme.finance.taxops.taxlot.review;

public final class PendingTaxLotReviews {
    private PendingTaxLotReviews() {}

    /** Starts a pending tax lot review in status proposed. */
    public static PendingTaxLotReview newPendingTaxLotReview(String code, String name) {
        return new PendingTaxLotReview(code, name, "", "", 0, false, 0, 0, "", PendingTaxLotReviewStatus.PROPOSED);
    }
}
