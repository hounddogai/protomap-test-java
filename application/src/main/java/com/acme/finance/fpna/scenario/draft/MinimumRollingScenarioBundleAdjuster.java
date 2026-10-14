package com.acme.finance.fpna.scenario.draft;

public record MinimumRollingScenarioBundleAdjuster(double minimum) implements RollingScenarioBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingScenarioBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
