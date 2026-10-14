package com.acme.finance.revrec.standaloneprice.adjustment;

public record MinimumRollingStandalonePriceReviewAdjuster(
        double minimum) implements RollingStandalonePriceReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingStandalonePriceReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
