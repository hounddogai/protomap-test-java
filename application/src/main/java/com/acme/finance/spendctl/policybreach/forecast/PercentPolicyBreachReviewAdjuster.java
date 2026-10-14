package com.acme.finance.spendctl.policybreach.forecast;

public record PercentPolicyBreachReviewAdjuster(double percent) implements PolicyBreachReviewStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
