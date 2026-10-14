package com.acme.finance.fpna.scenario.variance;

public record CapBatchedScenarioOverrideAdjuster(double cap) implements BatchedScenarioOverrideFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedScenarioOverride item, double value) {
        return Math.min(value, cap);
    }
}
