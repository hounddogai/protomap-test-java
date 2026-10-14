package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioPlanAdjuster(double step) implements ScenarioPlanAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
