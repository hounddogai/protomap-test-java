package com.acme.finance.fpna.scenario.schedule;

public record CapScenarioMilestoneAdjuster(double cap) implements ScenarioMilestoneStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScenarioMilestone item, double value) {
        return Math.min(value, cap);
    }
}
