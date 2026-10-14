package com.acme.finance.spendctl.purchasecard.review;

public record MinimumSeasonalPurchaseCardReviewAdjuster(double minimum) implements SeasonalPurchaseCardReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalPurchaseCardReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
