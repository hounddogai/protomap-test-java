package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalScenarioRollupAdjuster(double step) implements GlobalScenarioRollupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalScenarioRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
