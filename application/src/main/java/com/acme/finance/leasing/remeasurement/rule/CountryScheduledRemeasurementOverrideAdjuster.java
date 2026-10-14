package com.acme.finance.leasing.remeasurement.rule;

import java.util.Map;

public record CountryScheduledRemeasurementOverrideAdjuster(
        Map<String, Double> factors) implements ScheduledRemeasurementOverrideAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ScheduledRemeasurementOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
