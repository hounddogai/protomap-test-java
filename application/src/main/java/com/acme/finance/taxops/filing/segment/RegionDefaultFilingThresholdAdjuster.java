package com.acme.finance.taxops.filing.segment;

import java.util.Map;

public record RegionDefaultFilingThresholdAdjuster(
        Map<String, Double> factors) implements DefaultFilingThresholdModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(DefaultFilingThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
