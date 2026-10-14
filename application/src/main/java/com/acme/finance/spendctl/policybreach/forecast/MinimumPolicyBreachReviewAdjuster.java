package com.acme.finance.spendctl.policybreach.forecast;

public record MinimumPolicyBreachReviewAdjuster(double minimum) implements PolicyBreachReviewStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
