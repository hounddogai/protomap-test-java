package com.acme.finance.revrec.standaloneprice.adjustment;

public final class RollingStandalonePriceReviews {
    private RollingStandalonePriceReviews() {}

    /** Starts a rolling standalone price review in status proposed. */
    public static RollingStandalonePriceReview newRollingStandalonePriceReview(String code, String name) {
        return new RollingStandalonePriceReview(
                code,
                name,
                "",
                "",
                0,
                0.0,
                0,
                "",
                0.0,
                RollingStandalonePriceReviewStatus.PROPOSED);
    }
}
