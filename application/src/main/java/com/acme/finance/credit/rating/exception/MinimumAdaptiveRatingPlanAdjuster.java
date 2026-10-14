package com.acme.finance.credit.rating.exception;

public record MinimumAdaptiveRatingPlanAdjuster(double minimum) implements AdaptiveRatingPlanModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveRatingPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
