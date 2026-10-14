package com.acme.finance.fpna.scenario.variance;

public record MinimumBatchedScenarioOverrideAdjuster(double minimum) implements BatchedScenarioOverrideFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedScenarioOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
