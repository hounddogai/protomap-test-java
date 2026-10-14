package com.acme.finance.closeops.reconciliation.rule;

import java.util.Map;

public record LabelSeasonalReconciliationOverrideAdjuster(
        Map<String, Double> factors) implements SeasonalReconciliationOverrideAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SeasonalReconciliationOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
