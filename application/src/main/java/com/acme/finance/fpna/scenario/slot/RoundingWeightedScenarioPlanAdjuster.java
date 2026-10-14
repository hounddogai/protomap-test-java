package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedScenarioPlanAdjuster(double step) implements WeightedScenarioPlanAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedScenarioPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
