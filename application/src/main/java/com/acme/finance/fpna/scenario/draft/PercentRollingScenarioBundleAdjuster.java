package com.acme.finance.fpna.scenario.draft;

public record PercentRollingScenarioBundleAdjuster(double percent) implements RollingScenarioBundleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingScenarioBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
