package com.acme.finance.leasing.rightofuse.assignment;

import java.util.List;

public record TieredRightOfUseMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RightOfUseMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RightOfUseMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
