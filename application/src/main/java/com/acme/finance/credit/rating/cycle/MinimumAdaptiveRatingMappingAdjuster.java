package com.acme.finance.credit.rating.cycle;

public record MinimumAdaptiveRatingMappingAdjuster(double minimum) implements AdaptiveRatingMappingStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveRatingMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
