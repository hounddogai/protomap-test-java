package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitReviewAdjuster(double step) implements SpendLimitReviewStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
