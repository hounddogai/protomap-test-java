package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingSpendLimitReviewAdjuster(double step) implements RollingSpendLimitReviewAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingSpendLimitReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
