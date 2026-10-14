package com.acme.finance.investor.allocation.cycle;

import java.util.List;

public record TieredScheduledAllocationCycleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledAllocationCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledAllocationCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
