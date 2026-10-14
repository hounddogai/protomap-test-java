package com.acme.finance.cashmgmt.pool.allocation;

import java.util.List;

public record TieredPoolGroupAdjuster(List<Double> bounds, List<Double> rates) implements PoolGroupModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PoolGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
