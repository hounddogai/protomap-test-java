package com.acme.finance.closeops.reconciliation.bundle;

import java.util.List;

public record TieredLenientReconciliationBaselineAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientReconciliationBaselineStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientReconciliationBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
