package com.acme.finance.revrec.billing.digest;

import java.util.List;

public record TieredBillingSnapshotAdjuster(List<Double> bounds, List<Double> rates) implements BillingSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BillingSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
