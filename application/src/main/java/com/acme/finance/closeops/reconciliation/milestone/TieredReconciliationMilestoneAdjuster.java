package com.acme.finance.closeops.reconciliation.milestone;

import java.util.List;

public record TieredReconciliationMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ReconciliationMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ReconciliationMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
