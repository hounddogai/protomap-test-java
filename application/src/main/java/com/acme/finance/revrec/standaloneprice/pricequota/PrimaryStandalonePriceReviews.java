package com.acme.finance.revrec.standaloneprice.pricequota;

public final class PrimaryStandalonePriceReviews {
    private PrimaryStandalonePriceReviews() {}

    /** Starts a primary standalone price review in status idle. */
    public static PrimaryStandalonePriceReview newPrimaryStandalonePriceReview(String code, String label) {
        return new PrimaryStandalonePriceReview(
                code,
                label,
                0,
                "",
                0.0,
                0,
                0.0,
                PrimaryStandalonePriceReviewStatus.IDLE);
    }
}
