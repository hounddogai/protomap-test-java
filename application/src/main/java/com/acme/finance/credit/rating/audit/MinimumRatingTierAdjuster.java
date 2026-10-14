package com.acme.finance.credit.rating.audit;

public record MinimumRatingTierAdjuster(double minimum) implements RatingTierFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RatingTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
