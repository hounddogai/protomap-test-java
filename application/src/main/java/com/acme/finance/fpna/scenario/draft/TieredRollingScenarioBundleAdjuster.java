package com.acme.finance.fpna.scenario.draft;

import java.util.List;

public record TieredRollingScenarioBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingScenarioBundleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingScenarioBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
