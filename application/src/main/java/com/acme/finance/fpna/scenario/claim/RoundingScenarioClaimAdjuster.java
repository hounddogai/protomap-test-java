package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScenarioClaimAdjuster(double step) implements ScenarioClaimModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScenarioClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
