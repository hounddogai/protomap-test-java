package com.acme.finance.fpna.driver.metric;

import java.util.Map;

public record TitleDriverMetricAdjuster(Map<String, Double> factors) implements DriverMetricFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DriverMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
