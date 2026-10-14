package com.acme.finance.fpna.scenario.milestone;

public record MinimumScenarioBudgetAdjuster(double minimum) implements ScenarioBudgetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
