package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioAssignmentAdjuster(double step) implements ScenarioAssignmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
