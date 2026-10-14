package com.acme.finance.regreport.filing.metric;

import java.util.List;

public record TieredRollingFilingMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingFilingMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingFilingMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
