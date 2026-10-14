package com.acme.finance.spendctl.policybreach.forecast;

public record CapPolicyBreachReviewAdjuster(double cap) implements PolicyBreachReviewStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachReview item, double value) {
        return Math.min(value, cap);
    }
}
