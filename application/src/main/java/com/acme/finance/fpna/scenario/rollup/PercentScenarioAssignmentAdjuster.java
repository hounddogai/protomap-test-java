package com.acme.finance.fpna.scenario.rollup;

public record PercentScenarioAssignmentAdjuster(double percent) implements ScenarioAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
