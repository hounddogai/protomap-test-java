package com.acme.finance.spendctl.spendlimit.milestone;

public record PercentCappedSpendLimitReviewAdjuster(double percent) implements CappedSpendLimitReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedSpendLimitReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
