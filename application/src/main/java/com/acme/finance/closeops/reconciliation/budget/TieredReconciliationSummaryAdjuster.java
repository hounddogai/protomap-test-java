package com.acme.finance.closeops.reconciliation.budget;

import java.util.List;

public record TieredReconciliationSummaryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ReconciliationSummaryModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ReconciliationSummary item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
