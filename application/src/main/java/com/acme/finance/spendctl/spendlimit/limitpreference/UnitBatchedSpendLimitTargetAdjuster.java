package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.Map;

public record UnitBatchedSpendLimitTargetAdjuster(
        Map<String, Double> factors) implements BatchedSpendLimitTargetModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(BatchedSpendLimitTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
