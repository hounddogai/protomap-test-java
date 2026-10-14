package com.acme.finance.fpna.scenario.rollup;

public record PercentScenarioExceptionAdjuster(double percent) implements ScenarioExceptionStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
