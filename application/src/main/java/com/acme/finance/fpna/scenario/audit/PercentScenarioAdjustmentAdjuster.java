package com.acme.finance.fpna.scenario.audit;

public record PercentScenarioAdjustmentAdjuster(double percent) implements ScenarioAdjustmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
