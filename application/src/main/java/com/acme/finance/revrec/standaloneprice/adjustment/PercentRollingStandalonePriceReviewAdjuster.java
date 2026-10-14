package com.acme.finance.revrec.standaloneprice.adjustment;

public record PercentRollingStandalonePriceReviewAdjuster(
        double percent) implements RollingStandalonePriceReviewFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingStandalonePriceReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
