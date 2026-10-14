package com.acme.finance.cashmgmt.pool.manifest;

import java.util.List;

public record TieredPoolEstimateAdjuster(List<Double> bounds, List<Double> rates) implements PoolEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PoolEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
