package com.acme.finance.revrec.schedule.allocation;

import java.util.List;

public record TieredScheduleAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduleAllocationStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduleAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
