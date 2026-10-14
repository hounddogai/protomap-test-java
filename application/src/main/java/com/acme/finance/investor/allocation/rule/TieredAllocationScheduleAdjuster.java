package com.acme.finance.investor.allocation.rule;

import java.util.List;

public record TieredAllocationScheduleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AllocationScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AllocationSchedule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
