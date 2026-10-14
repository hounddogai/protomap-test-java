package com.acme.finance.closeops.reconciliation.cycle;

import java.util.List;

public record TieredLenientReconciliationSummaryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientReconciliationSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientReconciliationSummary item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
