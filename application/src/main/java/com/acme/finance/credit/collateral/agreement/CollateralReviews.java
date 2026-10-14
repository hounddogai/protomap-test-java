package com.acme.finance.credit.collateral.agreement;

public final class CollateralReviews {
    private CollateralReviews() {}

    /** Starts a collateral review in status new. */
    public static CollateralReview newCollateralReview(String code, String title) {
        return new CollateralReview(code, title, 0, 0.0, "", 0.0, 0, 0, 0, CollateralReviewStatus.NEW);
    }
}
