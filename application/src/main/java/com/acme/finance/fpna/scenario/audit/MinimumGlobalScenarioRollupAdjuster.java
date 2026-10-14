package com.acme.finance.fpna.scenario.audit;

public record MinimumGlobalScenarioRollupAdjuster(double minimum) implements GlobalScenarioRollupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalScenarioRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
