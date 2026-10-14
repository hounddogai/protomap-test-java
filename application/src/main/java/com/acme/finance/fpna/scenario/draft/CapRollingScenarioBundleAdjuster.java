package com.acme.finance.fpna.scenario.draft;

public record CapRollingScenarioBundleAdjuster(double cap) implements RollingScenarioBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingScenarioBundle item, double value) {
        return Math.min(value, cap);
    }
}
