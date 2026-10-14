package com.acme.finance.credit.rating.target;

public record MinimumCappedRatingPlanAdjuster(double minimum) implements CappedRatingPlanStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedRatingPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
