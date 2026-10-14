package com.acme.finance.leasing.renewal.policy;

import java.util.List;

public record TieredRollingRenewalMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingRenewalMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingRenewalMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
