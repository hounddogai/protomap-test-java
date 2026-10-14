package com.acme.finance.cashmgmt.pool.segment;

import java.util.List;

public record TieredPoolSegmentAdjuster(List<Double> bounds, List<Double> rates) implements PoolSegmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PoolSegment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
