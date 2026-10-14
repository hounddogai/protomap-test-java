package com.acme.finance.fpna.scenario.milestone;

public record MinimumRollingScenarioMilestoneAdjuster(double minimum) implements RollingScenarioMilestoneStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingScenarioMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
