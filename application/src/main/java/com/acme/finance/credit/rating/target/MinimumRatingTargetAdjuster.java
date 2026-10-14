package com.acme.finance.credit.rating.target;

public record MinimumRatingTargetAdjuster(double minimum) implements RatingTargetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RatingTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
