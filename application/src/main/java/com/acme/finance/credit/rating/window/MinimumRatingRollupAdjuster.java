package com.acme.finance.credit.rating.window;

public record MinimumRatingRollupAdjuster(double minimum) implements RatingRollupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RatingRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
