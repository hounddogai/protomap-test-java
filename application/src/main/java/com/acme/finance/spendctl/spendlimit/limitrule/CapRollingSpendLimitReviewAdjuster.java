package com.acme.finance.spendctl.spendlimit.limitrule;

public record CapRollingSpendLimitReviewAdjuster(double cap) implements RollingSpendLimitReviewAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingSpendLimitReview item, double value) {
        return Math.min(value, cap);
    }
}
