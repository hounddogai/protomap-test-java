package com.acme.finance.spendctl.spendlimit.preference;

public record PercentSpendLimitReviewAdjuster(double percent) implements SpendLimitReviewStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
