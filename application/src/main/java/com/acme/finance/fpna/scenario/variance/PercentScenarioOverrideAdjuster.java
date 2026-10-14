package com.acme.finance.fpna.scenario.variance;

public record PercentScenarioOverrideAdjuster(double percent) implements ScenarioOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
