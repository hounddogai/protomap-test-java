package com.acme.finance.credit.rating.budget;

public record MinimumRatingCycleAdjuster(double minimum) implements RatingCycleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RatingCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
