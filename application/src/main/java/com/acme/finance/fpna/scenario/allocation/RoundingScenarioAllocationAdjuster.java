package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioAllocationAdjuster(double step) implements ScenarioAllocationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
