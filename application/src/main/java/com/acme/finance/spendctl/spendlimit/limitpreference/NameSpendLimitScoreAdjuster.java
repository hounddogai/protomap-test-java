package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.Map;

public record NameSpendLimitScoreAdjuster(Map<String, Double> factors) implements SpendLimitScoreAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(SpendLimitScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
