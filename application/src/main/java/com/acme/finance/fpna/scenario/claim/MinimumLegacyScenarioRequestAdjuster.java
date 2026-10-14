package com.acme.finance.fpna.scenario.claim;

public record MinimumLegacyScenarioRequestAdjuster(double minimum) implements LegacyScenarioRequestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyScenarioRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
