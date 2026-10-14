package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.List;

public record TieredScheduledSweepPolicyAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledSweepPolicyFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledSweepPolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
