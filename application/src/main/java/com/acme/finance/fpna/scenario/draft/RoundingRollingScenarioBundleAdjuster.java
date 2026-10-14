package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingScenarioBundleAdjuster(double step) implements RollingScenarioBundleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingScenarioBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
