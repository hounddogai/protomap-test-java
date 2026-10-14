package com.acme.finance.credit.rating.threshold;

public record MinimumRatingThresholdAdjuster(double minimum) implements RatingThresholdStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RatingThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
