package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.List;

public record TieredGlobalSweepSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalSweepSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalSweepSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
