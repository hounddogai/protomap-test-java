package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioBaselineAdjuster(double step) implements ScenarioBaselineModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
