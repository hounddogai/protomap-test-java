package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioBudgetAdjuster(double step) implements ScenarioBudgetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
