package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioWindowAdjuster(double step) implements ScenarioWindowModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
