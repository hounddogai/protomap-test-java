package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.List;

public record TieredSweepAdjustmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SweepAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SweepAdjustment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
