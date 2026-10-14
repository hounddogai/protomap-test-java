package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.Map;

public record CategoryScheduledCashPositionBundleAdjuster(
        Map<String, Double> factors) implements ScheduledCashPositionBundleStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ScheduledCashPositionBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
