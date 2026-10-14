package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.List;

public record TieredScheduledSpendLimitMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledSpendLimitMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledSpendLimitMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
