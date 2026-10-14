package com.acme.finance.spendctl.spendlimit.preference;

public record MinimumSpendLimitReviewAdjuster(double minimum) implements SpendLimitReviewStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
