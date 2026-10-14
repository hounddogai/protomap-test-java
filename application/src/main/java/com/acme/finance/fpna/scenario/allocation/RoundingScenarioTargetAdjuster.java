package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioTargetAdjuster(double step) implements ScenarioTargetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
