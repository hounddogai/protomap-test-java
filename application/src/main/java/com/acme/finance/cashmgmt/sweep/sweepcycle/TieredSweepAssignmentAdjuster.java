package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.List;

public record TieredSweepAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SweepAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SweepAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
