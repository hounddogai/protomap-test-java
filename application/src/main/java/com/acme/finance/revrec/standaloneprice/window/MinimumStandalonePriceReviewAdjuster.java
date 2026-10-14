package com.acme.finance.revrec.standaloneprice.window;

public record MinimumStandalonePriceReviewAdjuster(double minimum) implements StandalonePriceReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
