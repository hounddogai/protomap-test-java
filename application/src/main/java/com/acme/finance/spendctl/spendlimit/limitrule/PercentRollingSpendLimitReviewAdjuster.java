package com.acme.finance.spendctl.spendlimit.limitrule;

public record PercentRollingSpendLimitReviewAdjuster(double percent) implements RollingSpendLimitReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingSpendLimitReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
