package com.acme.finance.revrec.billing.snapshot;

import java.util.Map;

public record TitleCappedBillingSnapshotAdjuster(Map<String, Double> factors) implements CappedBillingSnapshotStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CappedBillingSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
