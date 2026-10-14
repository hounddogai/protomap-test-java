package com.acme.finance.spendctl.policybreach.review;

public record MinimumSeasonalPolicyBreachReviewAdjuster(double minimum) implements SeasonalPolicyBreachReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalPolicyBreachReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
