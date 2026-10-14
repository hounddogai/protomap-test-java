package com.acme.finance.taxops.taxreturn.window;

public final class TaxReturnReviews {
    private TaxReturnReviews() {}

    /** Starts a tax return review in status created. */
    public static TaxReturnReview newTaxReturnReview(String code, String name) {
        return new TaxReturnReview(code, name, 0.0, "", false, 0, 0, "", "", "", TaxReturnReviewStatus.CREATED);
    }
}
