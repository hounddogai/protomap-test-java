package com.acme.finance.credit.limitbreach.snapshot;

import java.util.Map;

public record TitleLimitBreachSnapshotAdjuster(Map<String, Double> factors) implements LimitBreachSnapshotFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LimitBreachSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
