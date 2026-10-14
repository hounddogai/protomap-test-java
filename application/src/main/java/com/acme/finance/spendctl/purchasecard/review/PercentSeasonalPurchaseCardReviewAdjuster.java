package com.acme.finance.spendctl.purchasecard.review;

public record PercentSeasonalPurchaseCardReviewAdjuster(double percent) implements SeasonalPurchaseCardReviewFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalPurchaseCardReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
