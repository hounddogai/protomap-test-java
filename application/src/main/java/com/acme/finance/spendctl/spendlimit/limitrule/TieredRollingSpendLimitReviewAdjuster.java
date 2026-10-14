package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.List;

public record TieredRollingSpendLimitReviewAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingSpendLimitReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingSpendLimitReview item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
