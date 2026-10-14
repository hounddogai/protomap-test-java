package com.acme.finance.fpna.scenario.audit;

public record MinimumScenarioAdjustmentAdjuster(double minimum) implements ScenarioAdjustmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
