package com.acme.finance.leasing.renewal.claim;

import java.util.List;

public record TieredRenewalMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RenewalMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RenewalMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
