package com.acme.finance.spendctl.spendlimit.preference;

public record CapSpendLimitReviewAdjuster(double cap) implements SpendLimitReviewStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitReview item, double value) {
        return Math.min(value, cap);
    }
}
