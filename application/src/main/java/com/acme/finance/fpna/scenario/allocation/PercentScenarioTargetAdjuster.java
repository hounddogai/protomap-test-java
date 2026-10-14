package com.acme.finance.fpna.scenario.allocation;

public record PercentScenarioTargetAdjuster(double percent) implements ScenarioTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
