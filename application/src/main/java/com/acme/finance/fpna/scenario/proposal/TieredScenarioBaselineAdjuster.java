package com.acme.finance.fpna.scenario.proposal;

import java.util.List;

public record TieredScenarioBaselineAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScenarioBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScenarioBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
