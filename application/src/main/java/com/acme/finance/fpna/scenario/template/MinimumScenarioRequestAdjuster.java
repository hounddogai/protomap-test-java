package com.acme.finance.fpna.scenario.template;

public record MinimumScenarioRequestAdjuster(double minimum) implements ScenarioRequestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
