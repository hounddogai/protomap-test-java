package com.acme.finance.revrec.schedule.claim;

import java.util.List;

public record TieredRegionalScheduleItemAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalScheduleItemStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalScheduleItem item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
