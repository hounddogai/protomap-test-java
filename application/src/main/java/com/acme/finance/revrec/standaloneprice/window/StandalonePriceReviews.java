package com.acme.finance.revrec.standaloneprice.window;

public final class StandalonePriceReviews {
    private StandalonePriceReviews() {}

    /** Starts a standalone price review in status open. */
    public static StandalonePriceReview newStandalonePriceReview(String code, String label) {
        return new StandalonePriceReview(
                code,
                label,
                "",
                "",
                0.0,
                0.0,
                false,
                0.0,
                "",
                StandalonePriceReviewStatus.OPEN);
    }
}
