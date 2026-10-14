package com.acme.finance.fpna.scenario.milestone;

import java.util.List;

public record TieredRollingScenarioMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingScenarioMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingScenarioMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
