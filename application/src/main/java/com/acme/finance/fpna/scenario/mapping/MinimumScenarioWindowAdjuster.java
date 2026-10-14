package com.acme.finance.fpna.scenario.mapping;

public record MinimumScenarioWindowAdjuster(double minimum) implements ScenarioWindowModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
