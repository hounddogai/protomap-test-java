package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.Map;

public record TitleManualLimitBreachSnapshotAdjuster(
        Map<String, Double> factors) implements ManualLimitBreachSnapshotAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ManualLimitBreachSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
