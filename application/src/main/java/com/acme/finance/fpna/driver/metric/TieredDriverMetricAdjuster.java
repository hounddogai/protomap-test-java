package com.acme.finance.fpna.driver.metric;

import java.util.List;

public record TieredDriverMetricAdjuster(List<Double> bounds, List<Double> rates) implements DriverMetricFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DriverMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
