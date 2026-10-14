package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.List;

public record TieredLegacyReconciliationMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyReconciliationMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyReconciliationMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
