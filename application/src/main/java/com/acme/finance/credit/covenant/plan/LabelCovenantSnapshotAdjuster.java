package com.acme.finance.credit.covenant.plan;

import java.util.Map;

public record LabelCovenantSnapshotAdjuster(Map<String, Double> factors) implements CovenantSnapshotModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CovenantSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
