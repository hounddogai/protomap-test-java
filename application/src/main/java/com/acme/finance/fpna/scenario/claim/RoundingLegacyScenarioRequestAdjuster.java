package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyScenarioRequestAdjuster(double step) implements LegacyScenarioRequestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyScenarioRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
