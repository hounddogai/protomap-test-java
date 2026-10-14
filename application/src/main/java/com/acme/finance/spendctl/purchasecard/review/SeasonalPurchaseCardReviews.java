package com.acme.finance.spendctl.purchasecard.review;

import java.util.HashMap;

public final class SeasonalPurchaseCardReviews {
    private SeasonalPurchaseCardReviews() {}

    /** Starts a seasonal purchase card review in status idle. */
    public static SeasonalPurchaseCardReview newSeasonalPurchaseCardReview(String code, String title) {
        return new SeasonalPurchaseCardReview(
                code,
                title,
                0,
                new HashMap<>(),
                0.0,
                "",
                0.0,
                0,
                "",
                0.0,
                SeasonalPurchaseCardReviewStatus.IDLE);
    }
}
