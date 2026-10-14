package com.acme.finance.fpna.scenario.claim;

public record MinimumScenarioClaimAdjuster(double minimum) implements ScenarioClaimModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
