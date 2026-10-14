package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedScenarioOverrideAdjuster(double step) implements BatchedScenarioOverrideFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedScenarioOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
