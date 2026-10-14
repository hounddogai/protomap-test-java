package com.acme.finance.fpna.scenario.estimate;

public record MinimumScenarioQuotaAdjuster(double minimum) implements ScenarioQuotaModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
