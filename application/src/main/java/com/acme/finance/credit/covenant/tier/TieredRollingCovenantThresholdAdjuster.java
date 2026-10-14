package com.acme.finance.credit.covenant.tier;

import java.util.List;

public record TieredRollingCovenantThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingCovenantThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingCovenantThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
