package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.List;

public record TieredSweepOverrideAdjuster(List<Double> bounds, List<Double> rates) implements SweepOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SweepOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
