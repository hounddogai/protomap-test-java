package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.List;

public record TieredLenientReconciliationPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientReconciliationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientReconciliationPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
