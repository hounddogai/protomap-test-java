package com.acme.finance.fpna.scenario.schedule;

public record PercentScenarioMilestoneAdjuster(double percent) implements ScenarioMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
