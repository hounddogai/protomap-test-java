package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.List;

public record TieredStrictPeriodCloseMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictPeriodCloseMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictPeriodCloseMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
