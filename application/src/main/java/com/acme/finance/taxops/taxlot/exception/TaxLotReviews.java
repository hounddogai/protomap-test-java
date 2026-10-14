package com.acme.finance.taxops.taxlot.exception;

public final class TaxLotReviews {
    private TaxLotReviews() {}

    /** Starts a tax lot review in status draft. */
    public static TaxLotReview newTaxLotReview(String code, String name) {
        return new TaxLotReview(code, name, false, 0, "", 0, 0.0, "", TaxLotReviewStatus.DRAFT);
    }
}
