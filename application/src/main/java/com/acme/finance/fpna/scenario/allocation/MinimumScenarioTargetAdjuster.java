package com.acme.finance.fpna.scenario.allocation;

public record MinimumScenarioTargetAdjuster(double minimum) implements ScenarioTargetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
