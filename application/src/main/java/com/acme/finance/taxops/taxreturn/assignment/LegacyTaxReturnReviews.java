package com.acme.finance.taxops.taxreturn.assignment;

public final class LegacyTaxReturnReviews {
    private LegacyTaxReturnReviews() {}

    /** Starts a legacy tax return review in status open. */
    public static LegacyTaxReturnReview newLegacyTaxReturnReview(String code, String label) {
        return new LegacyTaxReturnReview(code, label, 0.0, 0, "", "", 0, 0.0, LegacyTaxReturnReviewStatus.OPEN);
    }
}
