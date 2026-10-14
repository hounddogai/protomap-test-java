package com.acme.finance.revrec.deferral.assignment;

import java.util.List;

public record TieredScheduledDeferralAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledDeferralAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledDeferralAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
