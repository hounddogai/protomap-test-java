package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.List;

public record TieredPolicyBreachMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PolicyBreachMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PolicyBreachMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
