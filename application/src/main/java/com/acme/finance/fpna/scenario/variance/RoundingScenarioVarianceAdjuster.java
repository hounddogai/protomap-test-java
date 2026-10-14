package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioVarianceAdjuster(double step) implements ScenarioVarianceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
