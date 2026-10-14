package com.acme.finance.fpna.scenario.milestone;

public record PercentScenarioBudgetAdjuster(double percent) implements ScenarioBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
