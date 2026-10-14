package com.acme.finance.leasing.remeasurement.agreement;

import java.util.Map;

public record CountryRemeasurementProfileAdjuster(Map<String, Double> factors) implements RemeasurementProfileStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(RemeasurementProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
