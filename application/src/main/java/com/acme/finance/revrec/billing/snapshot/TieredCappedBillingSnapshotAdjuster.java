package com.acme.finance.revrec.billing.snapshot;

import java.util.List;

public record TieredCappedBillingSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedBillingSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedBillingSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
