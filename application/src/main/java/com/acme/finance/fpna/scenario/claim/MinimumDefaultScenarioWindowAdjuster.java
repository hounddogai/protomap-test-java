package com.acme.finance.fpna.scenario.claim;

public record MinimumDefaultScenarioWindowAdjuster(double minimum) implements DefaultScenarioWindowAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultScenarioWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
