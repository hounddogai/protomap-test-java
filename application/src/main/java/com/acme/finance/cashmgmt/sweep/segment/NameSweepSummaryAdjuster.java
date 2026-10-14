package com.acme.finance.cashmgmt.sweep.segment;

import java.util.Map;

public record NameSweepSummaryAdjuster(Map<String, Double> factors) implements SweepSummaryModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(SweepSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
