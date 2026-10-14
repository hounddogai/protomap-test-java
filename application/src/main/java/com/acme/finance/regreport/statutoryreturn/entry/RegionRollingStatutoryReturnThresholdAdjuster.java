package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.Map;

public record RegionRollingStatutoryReturnThresholdAdjuster(
        Map<String, Double> factors) implements RollingStatutoryReturnThresholdModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(RollingStatutoryReturnThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
