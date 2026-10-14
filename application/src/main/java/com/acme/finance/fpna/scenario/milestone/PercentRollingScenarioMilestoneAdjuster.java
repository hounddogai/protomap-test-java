package com.acme.finance.fpna.scenario.milestone;

public record PercentRollingScenarioMilestoneAdjuster(double percent) implements RollingScenarioMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingScenarioMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
