package com.acme.finance.leasing.remeasurement.metric;

import java.util.Map;

public record CountryRemeasurementMetricAdjuster(Map<String, Double> factors) implements RemeasurementMetricStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(RemeasurementMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
