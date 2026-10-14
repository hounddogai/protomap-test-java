package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioOverrideAdjuster(double step) implements ScenarioOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
