package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.List;

public record TieredBatchedSpendLimitTargetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedSpendLimitTargetModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedSpendLimitTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
