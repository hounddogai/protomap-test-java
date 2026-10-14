package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalPurchaseCardReviewAdjuster(double step) implements SeasonalPurchaseCardReviewFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalPurchaseCardReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
