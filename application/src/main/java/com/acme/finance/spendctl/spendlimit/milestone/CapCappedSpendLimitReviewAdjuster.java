package com.acme.finance.spendctl.spendlimit.milestone;

public record CapCappedSpendLimitReviewAdjuster(double cap) implements CappedSpendLimitReviewAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedSpendLimitReview item, double value) {
        return Math.min(value, cap);
    }
}
