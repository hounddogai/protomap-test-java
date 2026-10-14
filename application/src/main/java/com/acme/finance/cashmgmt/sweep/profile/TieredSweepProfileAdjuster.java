package com.acme.finance.cashmgmt.sweep.profile;

import java.util.List;

public record TieredSweepProfileAdjuster(List<Double> bounds, List<Double> rates) implements SweepProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SweepProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
